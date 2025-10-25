package main.java.com.complexoesportivo.view.dto;

public class MaterialDTO {
    private String nome;
    private double valorLocacao;
    private double valorCaucao;
    private int quantidadeDisponivel;
    private int quantidadeTotal;
    
    public MaterialDTO(String nome, double valorLocacao, double valorCaucao, 
                      int quantidadeDisponivel, int quantidadeTotal) {
        this.nome = nome;
        this.valorLocacao = valorLocacao;
        this.valorCaucao = valorCaucao;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.quantidadeTotal = quantidadeTotal;
    }
    
    // Getters
    public String getNome() { return nome; }
    public double getValorLocacao() { return valorLocacao; }
    public double getValorCaucao() { return valorCaucao; }
    public int getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public int getQuantidadeTotal() { return quantidadeTotal; }
}