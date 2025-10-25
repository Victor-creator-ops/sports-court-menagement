package main.java.com.complexoesportivo.model.entities;

import java.time.LocalDateTime;
import java.util.Objects;

public class Reserva {
    private String id;
    private String cliente;
    private Quadra quadra;
    private LocalDateTime dataHora;
    private int duracaoHoras;
    private double valorTotal;
    private boolean checkinRealizado;
    private boolean cancelada;
    private String telefoneCliente;
    private String emailCliente;
    private LocalDateTime dataCriacao;
    
    public Reserva(String cliente, Quadra quadra, LocalDateTime dataHora, int duracaoHoras) {
        this.id = "RES" + System.currentTimeMillis();
        this.cliente = cliente;
        this.quadra = quadra;
        this.dataHora = dataHora;
        this.duracaoHoras = duracaoHoras;
        this.valorTotal = quadra.getValorHora() * duracaoHoras;
        this.checkinRealizado = false;
        this.cancelada = false;
        this.dataCriacao = LocalDateTime.now();
    }
    
    public boolean conflitoHorario(LocalDateTime dataHora, int duracaoHoras) {
        LocalDateTime fimThis = this.dataHora.plusHours(this.duracaoHoras);
        LocalDateTime fimOther = dataHora.plusHours(duracaoHoras);
        
        return dataHora.isBefore(fimThis) && fimOther.isAfter(this.dataHora);
    }
    
    public void realizarCheckin() {
        this.checkinRealizado = true;
    }
    
    public void cancelar() {
        this.cancelada = true;
    }
    
    public boolean isAtiva() {
        return !cancelada && dataHora.isAfter(LocalDateTime.now());
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    
    public Quadra getQuadra() { return quadra; }
    public void setQuadra(Quadra quadra) { this.quadra = quadra; }
    
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    
    public int getDuracaoHoras() { return duracaoHoras; }
    public void setDuracaoHoras(int duracaoHoras) { this.duracaoHoras = duracaoHoras; }
    
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    
    public boolean isCheckinRealizado() { return checkinRealizado; }
    public void setCheckinRealizado(boolean checkinRealizado) { this.checkinRealizado = checkinRealizado; }
    
    public boolean isCancelada() { return cancelada; }
    public void setCancelada(boolean cancelada) { this.cancelada = cancelada; }
    
    public String getTelefoneCliente() { return telefoneCliente; }
    public void setTelefoneCliente(String telefoneCliente) { this.telefoneCliente = telefoneCliente; }
    
    public String getEmailCliente() { return emailCliente; }
    public void setEmailCliente(String emailCliente) { this.emailCliente = emailCliente; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reserva reserva = (Reserva) o;
        return Objects.equals(id, reserva.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("Reserva %s - %s | %s | %s | R$ %.2f | %s", 
                id, cliente, quadra.getTipo(), 
                dataHora.toString(), valorTotal,
                cancelada ? "CANCELADA" : checkinRealizado ? "CHECK-IN REALIZADO" : "CONFIRMADA");
    }
}