package main.java.com.complexoesportivo.controller;

import main.java.com.complexoesportivo.model.entities.Reserva;
import main.java.com.complexoesportivo.model.services.ReservaService;
import java.time.LocalDateTime;
import java.util.List;

public class ReservaController {
    private ReservaService reservaService;

    public ReservaController() {
        this.reservaService = new ReservaService();
    }

    public Reserva fazerReserva(String cliente, String quadraId, LocalDateTime dataHora, int duracaoHoras, String telefone, String email) {
        try {
            return reservaService.fazerReserva(cliente, quadraId, dataHora, duracaoHoras, telefone, email);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao fazer reserva: " + e.getMessage());
        }
    }

    public boolean verificarDisponibilidade(String quadraId, LocalDateTime dataHora, int ducaraoHoras) {
        return reservaService.verificarDisponibilidade(quadraId, dataHora, ducaraoHoras);
    }

    public void processarCheckin(String reservaId) {
        try {
            reservaService.processarCheckin(reservaId);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao processar check-in: " + e.getMessage());
        }
    }

    public void cancelarReserva(String reservaId) {
        try {
            reservaService.cancelarReserva(reservaId);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao cancelar reserva: " + e.getMessage());
        }
    }

    public List<Reserva> listarReservas() {
        return reservaService.listarReservas();
    }
}