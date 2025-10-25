package main.java.com.complexoesportivo.model.services;

import main.java.com.complexoesportivo.model.entities.ComandaBar;
import main.java.com.complexoesportivo.model.entities.ItemComanda;
import main.java.com.complexoesportivo.model.entities.ProdutoBar;
import main.java.com.complexoesportivo.model.repositories.ProdutoBarRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BarService {
    private ProdutoBarRepository produtoRepository;
    private List<ComandaBar> comandas;
    
    public BarService() {
        this.produtoRepository = ProdutoBarRepository.getInstance();
        this.comandas = new ArrayList<>();
    }
    
    public ComandaBar abrirComanda(String cliente) {
        ComandaBar comanda = new ComandaBar(cliente);
        comandas.add(comanda);
        return comanda;
    }
    
    public void adicionarItemComanda(String comandaId, String codigoBarras, int quantidade) {
        ComandaBar comanda = buscarComandaPorId(comandaId);
        Optional<ProdutoBar> produtoOpt = produtoRepository.buscarPorCodigoBarras(codigoBarras);
        
        if (produtoOpt.isPresent()) {
            ProdutoBar produto = produtoOpt.get();
            if (produto.getQuantidadeEstoque() >= quantidade) {
                // Simular venda - em implementação real atualizaria estoque
                comanda.adicionarItem(produto, quantidade);
            } else {
                throw new IllegalStateException("Estoque insuficiente. Disponível: " + 
                                               produto.getQuantidadeEstoque());
            }
        } else {
            throw new IllegalArgumentException("Produto não encontrado: " + codigoBarras);
        }
    }
    
    public double fecharComanda(String comandaId) {
        ComandaBar comanda = buscarComandaPorId(comandaId);
        comanda.fechar();
        return comanda.getTotal();
    }
    
    public List<ProdutoBar> listarProdutosDisponiveis() {
        return produtoRepository.buscarComEstoque();
    }
    
    public List<ProdutoBar> listarTodosProdutos() {
        return produtoRepository.buscarTodos();
    }
    
    private ComandaBar buscarComandaPorId(String comandaId) {
        return comandas.stream()
                .filter(c -> c.getId().equals(comandaId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Comanda não encontrada: " + comandaId));
    }
    
    public List<ComandaBar> listarComandasAbertas() {
        return comandas.stream()
                .filter(comanda -> !comanda.isFechada())
                .toList();
    }
}