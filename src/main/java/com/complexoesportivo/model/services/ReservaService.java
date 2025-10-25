package main.java.com.complexoesportivo.model.services;

import main.java.com.complexoesportivo.model.entities.Quadra;
import main.java.com.complexoesportivo.model.entities.Reserva;
import main.java.com.complexoesportivo.model.repositories.QuadraRepository;
import main.java.com.complexoesportivo.model.repositories.ReservaRepository;
import java.time.LocalDateTime;
import java.util.List;

public class ReservaService {
    private ReservaRepository reservaRepository;
    private QuadraRepository quadraRepository;
    private MensagemService mensagemService;
    
    public ReservaService() {
        this.reservaRepository = ReservaRepository.getIntancia();
        this.quadraRepository = QuadraRepository.getInstance();
        this.mensagemService = new MensagemService();
    }
    
    public Reserva fazerReserva(String cliente, String quadraId, LocalDateTime dataHora, 
                               int duracaoHoras, String telefone, String email) {
        Quadra quadra = quadraRepository.buscarPorId(quadraId)
                .orElseThrow(() -> new IllegalArgumentException("Quadra não encontrada"));
        
        if (!quadra.isDisponivel()) {
            throw new IllegalStateException("Quadra não está disponível para reservas");
        }
        
        if (!verificarDisponibilidade(quadraId, dataHora, duracaoHoras)) {
            throw new IllegalStateException("Quadra não disponível no horário solicitado");
        }
        
        Reserva reserva = new Reserva(cliente, quadra, dataHora, duracaoHoras);
        reserva.setTelefoneCliente(telefone);
        reserva.setEmailCliente(email);
        
        reservaRepository.salvar(reserva);
        mensagemService.enviarConfirmacaoReserva(reserva);
        
        return reserva;
    }
    
    public boolean verificarDisponibilidade(String quadraId, LocalDateTime dataHora, int duracaoHoras) {
        LocalDateTime fim = dataHora.plusHours(duracaoHoras);
        List<Reserva> reservasConflitantes = reservaRepository
                .buscarPorQuadraEPeriodo(quadraId, dataHora, fim);
        
        return reservasConflitantes.isEmpty();
    }
    
    public void processarCheckin(String reservaId) {
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
                .orElseThrow(() -> new IllegalArgumentException("Reserva não encontrada"));
        
        reserva.realizarCheckin();
        reservaRepository.salvar(reserva);
    }
    
    public void cancelarReserva(String reservaId) {
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
                .orElseThrow(() -> new IllegalArgumentException("Reserva não encontrada"));
        
        reserva.cancelar();
        reservaRepository.salvar(reserva);
    }
    
    public List<Reserva> listarReservas() {
        return reservaRepository.buscarTodas();
    }
    
    public List<Reserva> listarReservasPorCliente(String cliente) {
        return reservaRepository.buscarPorCliente(cliente);
    }
    
    public List<Quadra> listarQuadrasDisponiveis() {
        return quadraRepository.buscarDisponiveis();
    }
    
    public List<Quadra> listarTodasQuadras() {
        return quadraRepository.buscarTodas();
    }
}