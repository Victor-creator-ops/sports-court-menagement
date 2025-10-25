package main.java.com.complexoesportivo.view.dto;

import java.time.LocalDateTime;

public class ReservaDTO {
    private String id;
    private String cliente;
    private String quadraTipo;
    private LocalDateTime dataHora;
    private int duracaoHoras;
    private double valorTotal;
    private String status;
    
    public ReservaDTO(String id, String cliente, String quadraTipo, LocalDateTime dataHora, 
                     int duracaoHoras, double valorTotal, String status) {
        this.id = id;
        this.cliente = cliente;
        this.quadraTipo = quadraTipo;
        this.dataHora = dataHora;
        this.duracaoHoras = duracaoHoras;
        this.valorTotal = valorTotal;
        this.status = status;
    }
    
    // Getters
    public String getId() { return id; }
    public String getCliente() { return cliente; }
    public String getQuadraTipo() { return quadraTipo; }
    public LocalDateTime getDataHora() { return dataHora; }
    public int getDuracaoHoras() { return duracaoHoras; }
    public double getValorTotal() { return valorTotal; }
    public String getStatus() { return status; }
}