package main.java.com.complexoesportivo.controller;

import main.java.com.complexoesportivo.model.entities.ComandaBar;
import main.java.com.complexoesportivo.model.entities.ProdutoBar;
import main.java.com.complexoesportivo.model.services.BarService;
import java.util.List;

public class BarController {
    private BarService barService;
    
    public BarController() {
        this.barService = new BarService();
    }
    
    public ComandaBar abrirComanda(String cliente) {
        return barService.abrirComanda(cliente);
    }
    
    public void adicionarItemComanda(String comandaId, String codigoBarras, int quantidade) {
        try {
            barService.adicionarItemComanda(comandaId, codigoBarras, quantidade);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao adicionar item: " + e.getMessage());
        }
    }
    
    public double fecharComanda(String comandaId) {
        try {
            return barService.fecharComanda(comandaId);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao fechar comanda: " + e.getMessage());
        }
    }
    
    public List<ProdutoBar> listarProdutosDisponiveis() {
        return barService.listarProdutosDisponiveis();
    }
    
    public List<ProdutoBar> listarTodosProdutos() {
        return barService.listarTodosProdutos();
    }
    
    public List<ComandaBar> listarComandasAbertas() {
        return barService.listarComandasAbertas();
    }
}