package main.java.com.complexoesportivo.model.entities;

import java.time.LocalDateTime;
import java.util.Objects;

public class ProdutoBar {
    private String nome;
    private double preco;
    private int quantidadeEstoque;
    private String codigoBarras;
    private LocalDateTime dataValidade;
    private String categoria;
    private boolean ativo;
    
    public ProdutoBar(String nome, double preco, int quantidadeEstoque, String codigoBarras) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.codigoBarras = codigoBarras;
        this.dataValidade = LocalDateTime.now().plusMonths(6);
        this.categoria = "Geral";
        this.ativo = true;
    }
    
    public ProdutoBar(String nome, double preco, int quantidadeEstoque, 
                     String codigoBarras, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.codigoBarras = codigoBarras;
        this.dataValidade = LocalDateTime.now().plusMonths(6);
        this.categoria = categoria;
        this.ativo = true;
    }
    
    public boolean vender(int quantidade) {
        if (quantidade <= quantidadeEstoque && ativo) {
            quantidadeEstoque -= quantidade;
            return true;
        }
        return false;
    }
    
    public void reporEstoque(int quantidade) {
        quantidadeEstoque += quantidade;
    }
    
    public boolean isValido() {
        return dataValidade.isAfter(LocalDateTime.now()) && ativo;
    }
    
    public boolean isEmEstoque() {
        return quantidadeEstoque > 0 && isValido();
    }
    
    // Getters and Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
    
    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public void setQuantidadeEstoque(int quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }
    
    public String getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }
    
    public LocalDateTime getDataValidade() { return dataValidade; }
    public void setDataValidade(LocalDateTime dataValidade) { this.dataValidade = dataValidade; }
    
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProdutoBar that = (ProdutoBar) o;
        return Objects.equals(codigoBarras, that.codigoBarras);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(codigoBarras);
    }
    
    @Override
    public String toString() {
        return String.format("Produto: %s | R$ %.2f | Estoque: %d | Categoria: %s | %s",
                nome, preco, quantidadeEstoque, categoria,
                isEmEstoque() ? "✅" : "❌");
    }
}