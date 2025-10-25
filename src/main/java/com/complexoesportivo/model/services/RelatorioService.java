package main.java.com.complexoesportivo.model.services;

import main.java.com.complexoesportivo.model.entities.Reserva;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RelatorioService {
    private ReservaService reservaService;
    private FinanceiroService financeiroService;
    
    public RelatorioService() {
        this.reservaService = new ReservaService();
        this.financeiroService = new FinanceiroService();
    }
    
    public RelatorioOcupacao gerarRelatorioOcupacao(LocalDate dataInicio, LocalDate dataFim) {
        List<Reserva> reservas = reservaService.listarReservas();
        
        long totalReservas = reservas.stream()
                .filter(r -> !r.isCancelada())
                .count();
        
        long reservasComCheckin = reservas.stream()
                .filter(r -> !r.isCancelada() && r.isCheckinRealizado())
                .count();
        
        double taxaOcupacao = totalReservas > 0 ? 
                (double) reservasComCheckin / totalReservas * 100 : 0;
        
        return new RelatorioOcupacao(totalReservas, reservasComCheckin, taxaOcupacao, dataInicio, dataFim);
    }
    
    public Map<String, Double> gerarReceitaPorLinha() {
        // Simulação - em implementação real viria do FinanceiroService
        return Map.of(
            "Quadras", 15000.0,
            "Materiais", 3000.0,
            "Bar", 5000.0
        );
    }
    
    public Map<String, Long> gerarCurvaABC() {
        List<Reserva> reservas = reservaService.listarReservas();
        
        return reservas.stream()
                .filter(r -> !r.isCancelada())
                .collect(Collectors.groupingBy(
                    r -> r.getQuadra().getTipo(),
                    Collectors.counting()
                ));
    }
    
    // Classe interna para relatório de ocupação
    public static class RelatorioOcupacao {
        private long totalReservas;
        private long reservasComCheckin;
        private double taxaOcupacao;
        private LocalDate dataInicio;
        private LocalDate dataFim;
        
        public RelatorioOcupacao(long totalReservas, long reservasComCheckin, 
                               double taxaOcupacao, LocalDate dataInicio, LocalDate dataFim) {
            this.totalReservas = totalReservas;
            this.reservasComCheckin = reservasComCheckin;
            this.taxaOcupacao = taxaOcupacao;
            this.dataInicio = dataInicio;
            this.dataFim = dataFim;
        }
        
        // Getters
        public long getTotalReservas() { return totalReservas; }
        public long getReservasComCheckin() { return reservasComCheckin; }
        public double getTaxaOcupacao() { return taxaOcupacao; }
        public LocalDate getDataInicio() { return dataInicio; }
        public LocalDate getDataFim() { return dataFim; }
    }
}