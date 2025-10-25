package main.java.com.complexoesportivo.model.entities;

import java.util.Objects;

public class ItemComanda {
    private ProdutoBar produto;
    private int quantidade;
    private double precoUnitario;
    
    public ItemComanda(ProdutoBar produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = produto.getPreco();
    }
    
    public double getSubtotal() {
        return precoUnitario * quantidade;
    }
    
    public void aumentarQuantidade(int quantidadeAdicional) {
        this.quantidade += quantidadeAdicional;
    }
    
    public void diminuirQuantidade(int quantidadeReduzir) {
        if (this.quantidade - quantidadeReduzir >= 0) {
            this.quantidade -= quantidadeReduzir;
        }
    }
    
    // Getters and Setters
    public ProdutoBar getProduto() { return produto; }
    public void setProduto(ProdutoBar produto) { this.produto = produto; }
    
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    
    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemComanda that = (ItemComanda) o;
        return Objects.equals(produto, that.produto);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(produto);
    }
    
    @Override
    public String toString() {
        return String.format("%s x%d = R$ %.2f", 
                produto.getNome(), quantidade, getSubtotal());
    }
}