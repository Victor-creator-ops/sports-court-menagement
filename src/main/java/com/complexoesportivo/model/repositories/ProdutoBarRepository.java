package main.java.com.complexoesportivo.model.repositories;

import main.java.com.complexoesportivo.model.entities.ProdutoBar;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProdutoBarRepository {
    private List<ProdutoBar> produtos;
    private static ProdutoBarRepository instance;
    
    private ProdutoBarRepository() {
        this.produtos = new ArrayList<>();
        inicializarDados();
    }
    
    public static synchronized ProdutoBarRepository getInstance() {
        if (instance == null) {
            instance = new ProdutoBarRepository();
        }
        return instance;
    }
    
    private void inicializarDados() {
        // Initialize with sample data
        produtos.add(new ProdutoBar("Refrigerante", 5.0, 50, "BEB001"));
        produtos.add(new ProdutoBar("Sanduíche", 12.0, 30, "ALI001"));
        produtos.add(new ProdutoBar("Água Mineral", 3.0, 100, "BEB002"));
        produtos.add(new ProdutoBar("Suco Natural", 8.0, 25, "BEB003"));
        produtos.add(new ProdutoBar("Porção de Batata", 15.0, 20, "ALI002"));
        produtos.add(new ProdutoBar("Cerveja", 7.0, 60, "BEB004"));
    }
    
    public Optional<ProdutoBar> buscarPorCodigoBarras(String codigoBarras) {
        return produtos.stream()
                .filter(produto -> produto.getCodigoBarras().equals(codigoBarras))
                .findFirst();
    }
    
    public Optional<ProdutoBar> buscarPorNome(String nome) {
        return produtos.stream()
                .filter(produto -> produto.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }
    
    public List<ProdutoBar> buscarTodos() {
        return new ArrayList<>(produtos);
    }
    
    public List<ProdutoBar> buscarComEstoque() {
        return produtos.stream()
                .filter(produto -> produto.getQuantidadeEstoque() > 0)
                .collect(Collectors.toList());
    }
    
    public List<ProdutoBar> buscarProximosVencimento() {
        LocalDateTime limite = LocalDateTime.now().plusDays(7);
        return produtos.stream()
                .filter(produto -> produto.getDataValidade().isBefore(limite))
                .collect(Collectors.toList());
    }
    
    public void salvar(ProdutoBar produto) {
        // Remove existing product with same barcode and add new one
        produtos.removeIf(p -> p.getCodigoBarras().equals(produto.getCodigoBarras()));
        produtos.add(produto);
    }
    
    public boolean atualizarEstoque(String codigoBarras, int quantidade) {
        Optional<ProdutoBar> produtoOpt = buscarPorCodigoBarras(codigoBarras);
        if (produtoOpt.isPresent()) {
            ProdutoBar produto = produtoOpt.get();
            // In a real implementation, we would update stock
            return true;
        }
        return false;
    }
}