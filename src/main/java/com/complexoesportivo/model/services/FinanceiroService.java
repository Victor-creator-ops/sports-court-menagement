package main.java.com.complexoesportivo.model.services;

import main.java.com.complexoesportivo.model.entities.Reserva;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FinanceiroService {
    private List<Transacao> transacoes;
    private ReservaService reservaService;
    
    public FinanceiroService() {
        this.transacoes = new ArrayList<>();
        this.reservaService = new ReservaService();
    }
    
    public void registrarVenda(double valor, String descricao, String tipo) {
        Transacao transacao = new Transacao(valor, descricao, LocalDateTime.now(), tipo);
        transacoes.add(transacao);
    }
    
    public double calcularReceitaDiaria(LocalDate data) {
        return transacoes.stream()
                .filter(t -> t.getData().toLocalDate().equals(data))
                .mapToDouble(Transacao::getValor)
                .sum();
    }
    
    public double calcularReceitaMensal(int mes, int ano) {
        return transacoes.stream()
                .filter(t -> t.getData().getMonthValue() == mes && t.getData().getYear() == ano)
                .mapToDouble(Transacao::getValor)
                .sum();
    }
    
    public double calcularTicketMedio() {
        if (transacoes.isEmpty()) return 0;
        return transacoes.stream()
                .mapToDouble(Transacao::getValor)
                .average()
                .orElse(0);
    }
    
    public double calcularOcupacaoMedia() {
        List<Reserva> reservas = reservaService.listarReservas();
        if (reservas.isEmpty()) return 0;
        
        long reservasComCheckin = reservas.stream()
                .filter(Reserva::isCheckinRealizado)
                .count();
        
        return (double) reservasComCheckin / reservas.size() * 100;
    }
    
    public RelatorioFinanceiro gerarRelatorioDiario(LocalDate data) {
        double receita = calcularReceitaDiaria(data);
        int totalTransacoes = (int) transacoes.stream()
                .filter(t -> t.getData().toLocalDate().equals(data))
                .count();
        
        return new RelatorioFinanceiro(receita, totalTransacoes, data);
    }
    
    // Classe interna para transações
    public static class Transacao {
        private double valor;
        private String descricao;
        private LocalDateTime data;
        private String tipo; // "RESERVA", "BAR", "MATERIAL"
        
        public Transacao(double valor, String descricao, LocalDateTime data, String tipo) {
            this.valor = valor;
            this.descricao = descricao;
            this.data = data;
            this.tipo = tipo;
        }
        
        public double getValor() { return valor; }
        public String getDescricao() { return descricao; }
        public LocalDateTime getData() { return data; }
        public String getTipo() { return tipo; }
    }
    
    // Classe interna para relatório
    public static class RelatorioFinanceiro {
        private double receita;
        private int totalTransacoes;
        private LocalDate data;
        private double ticketMedio;
        
        public RelatorioFinanceiro(double receita, int totalTransacoes, LocalDate data) {
            this.receita = receita;
            this.totalTransacoes = totalTransacoes;
            this.data = data;
            this.ticketMedio = totalTransacoes > 0 ? receita / totalTransacoes : 0;
        }
        
        // Getters
        public double getReceita() { return receita; }
        public int getTotalTransacoes() { return totalTransacoes; }
        public LocalDate getData() { return data; }
        public double getTicketMedio() { return ticketMedio; }
    }
}