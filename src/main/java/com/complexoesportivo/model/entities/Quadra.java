package main.java.com.complexoesportivo.model.entities;

import java.util.Objects;

public class Quadra {
    private String id;
    private String tipo;
    private double valorHora;
    private boolean disponivel;
    private String descricao;
    
    public Quadra(String id, String tipo, double valorHora) {
        this.id = id;
        this.tipo = tipo;
        this.valorHora = valorHora;
        this.disponivel = true;
        this.descricao = "";
    }
    
    public Quadra(String id, String tipo, double valorHora, String descricao) {
        this.id = id;
        this.tipo = tipo;
        this.valorHora = valorHora;
        this.disponivel = true;
        this.descricao = descricao;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    
    public double getValorHora() { return valorHora; }
    public void setValorHora(double valorHora) { this.valorHora = valorHora; }
    
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Quadra quadra = (Quadra) o;
        return Objects.equals(id, quadra.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("Quadra %s - %s (R$ %.2f/hora) - %s", 
                id, tipo, valorHora, disponivel ? "Disponível" : "Indisponível");
    }
}