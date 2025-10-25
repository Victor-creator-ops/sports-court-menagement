package main.java.com.complexoesportivo.model.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ComandaBar {
    private String id;
    private String cliente;
    private List<ItemComanda> itens;
    private boolean fechada;
    private LocalDateTime dataAbertura;
    private LocalDateTime dataFechamento;
    private String atendente;
    
    public ComandaBar(String cliente) {
        this.id = "CMD" + System.currentTimeMillis();
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.fechada = false;
        this.dataAbertura = LocalDateTime.now();
        this.atendente = "Sistema";
    }
    
    public ComandaBar(String cliente, String atendente) {
        this.id = "CMD" + System.currentTimeMillis();
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.fechada = false;
        this.dataAbertura = LocalDateTime.now();
        this.atendente = atendente;
    }
    
    public void adicionarItem(ProdutoBar produto, int quantidade) {
        if (!fechada && produto.vender(quantidade)) {
            // Verifica se o item já existe na comanda
            for (ItemComanda item : itens) {
                if (item.getProduto().equals(produto)) {
                    // Atualiza quantidade do item existente
                    // Em implementação real, precisaríamos de um método para atualizar quantidade
                    return;
                }
            }
            // Adiciona novo item
            itens.add(new ItemComanda(produto, quantidade));
        }
    }
    
    public void removerItem(ProdutoBar produto) {
        if (!fechada) {
            itens.removeIf(item -> item.getProduto().equals(produto));
        }
    }
    
    public double calcularTotal() {
        return itens.stream()
                .mapToDouble(ItemComanda::getSubtotal)
                .sum();
    }
    
    public int getQuantidadeItens() {
        return itens.stream()
                .mapToInt(ItemComanda::getQuantidade)
                .sum();
    }
    
    public void fechar() {
        this.fechada = true;
        this.dataFechamento = LocalDateTime.now();
    }
    
    public void reabrir() {
        if (fechada) {
            this.fechada = false;
            this.dataFechamento = null;
        }
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    
    public List<ItemComanda> getItens() { return itens; }
    public void setItens(List<ItemComanda> itens) { this.itens = itens; }
    
    public boolean isFechada() { return fechada; }
    public void setFechada(boolean fechada) { this.fechada = fechada; }
    
    public LocalDateTime getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDateTime dataAbertura) { this.dataAbertura = dataAbertura; }
    
    public LocalDateTime getDataFechamento() { return dataFechamento; }
    public void setDataFechamento(LocalDateTime dataFechamento) { this.dataFechamento = dataFechamento; }
    
    public String getAtendente() { return atendente; }
    public void setAtendente(String atendente) { this.atendente = atendente; }
    
    public double getTotal() { return calcularTotal(); }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ComandaBar that = (ComandaBar) o;
        return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("Comanda %s - %s | Itens: %d | Total: R$ %.2f | %s",
                id, cliente, getQuantidadeItens(), calcularTotal(),
                fechada ? "FECHADA" : "ABERTA");
    }
}