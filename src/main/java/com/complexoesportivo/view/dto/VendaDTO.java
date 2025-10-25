package main.java.com.complexoesportivo.view.dto;

import java.time.LocalDateTime;

public class VendaDTO {
    private String id;
    private String cliente;
    private double valorTotal;
    private LocalDateTime data;
    private String tipo; // "RESERVA", "BAR", "MATERIAL"
    
    public VendaDTO(String id, String cliente, double valorTotal, LocalDateTime data, String tipo) {
        this.id = id;
        this.cliente = cliente;
        this.valorTotal = valorTotal;
        this.data = data;
        this.tipo = tipo;
    }
    
    // Getters
    public String getId() { return id; }
    public String getCliente() { return cliente; }
    public double getValorTotal() { return valorTotal; }
    public LocalDateTime getData() { return data; }
    public String getTipo() { return tipo; }
}