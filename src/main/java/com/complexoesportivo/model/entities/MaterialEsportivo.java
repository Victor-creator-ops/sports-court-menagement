package main.java.com.complexoesportivo.model.entities;

import java.util.Objects;

public class MaterialEsportivo {
    private String nome;
    private double valorLocacao;
    private double valorCaucao;
    private int quantidadeDisponivel;
    private int quantidadeTotal;
    
    public MaterialEsportivo(String nome, double valorLocacao, double valorCaucao) {
        this.nome = nome;
        this.valorLocacao = valorLocacao;
        this.valorCaucao = valorCaucao;
        this.quantidadeTotal = 10; // Default quantity
        this.quantidadeDisponivel = 10;
    }
    
    public void alugar(int quantidade) {
        if (quantidade <= quantidadeDisponivel) {
            quantidadeDisponivel -= quantidade;
        } else {
            throw new IllegalArgumentException("Quantidade indisponível para aluguel");
        }
    }
    
    public void devolver(int quantidade) {
        quantidadeDisponivel += quantidade;
        if (quantidadeDisponivel > quantidadeTotal) {
            quantidadeDisponivel = quantidadeTotal;
        }
    }
    
    // Getters and Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public double getValorLocacao() { return valorLocacao; }
    public void setValorLocacao(double valorLocacao) { this.valorLocacao = valorLocacao; }
    
    public double getValorCaucao() { return valorCaucao; }
    public void setValorCaucao(double valorCaucao) { this.valorCaucao = valorCaucao; }
    
    public int getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public void setQuantidadeDisponivel(int quantidadeDisponivel) { 
        this.quantidadeDisponivel = quantidadeDisponivel; 
    }
    
    public int getQuantidadeTotal() { return quantidadeTotal; }
    public void setQuantidadeTotal(int quantidadeTotal) { 
        this.quantidadeTotal = quantidadeTotal; 
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MaterialEsportivo that = (MaterialEsportivo) o;
        return Objects.equals(nome, that.nome);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }
    
    @Override
    public String toString() {
        return String.format("Material: %s | Aluguel: R$ %.2f/h | Caução: R$ %.2f | Disponível: %d/%d",
                nome, valorLocacao, valorCaucao, quantidadeDisponivel, quantidadeTotal);
    }
}