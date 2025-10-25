package main.java.com.complexoesportivo.view.console;

import main.java.com.complexoesportivo.controller.BarController;
import main.java.com.complexoesportivo.model.entities.ComandaBar;
import main.java.com.complexoesportivo.model.entities.ProdutoBar;
import java.util.List;
import java.util.Scanner;

public class BarView {
    private BarController barController;
    private Scanner scanner;
    
    public BarView() {
        this.barController = new BarController();
        this.scanner = new Scanner(System.in);
    }
    
    public void exibirMenuBar() {
        while (true) {
            System.out.println("\n=== MENU BAR/PDV ===");
            System.out.println("1. Abrir Comanda");
            System.out.println("2. Adicionar Item à Comanda");
            System.out.println("3. Fechar Comanda");
            System.out.println("4. Listar Produtos");
            System.out.println("5. Listar Comandas Abertas");
            System.out.println("6. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            
            switch (opcao) {
                case 1:
                    abrirComanda();
                    break;
                case 2:
                    adicionarItemComanda();
                    break;
                case 3:
                    fecharComanda();
                    break;
                case 4:
                    listarProdutos();
                    break;
                case 5:
                    listarComandasAbertas();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private void abrirComanda() {
        System.out.println("\n--- ABRIR COMANDA ---");
        
        System.out.print("Nome do cliente: ");
        String cliente = scanner.nextLine();
        
        ComandaBar comanda = barController.abrirComanda(cliente);
        System.out.println("✓ Comanda aberta com sucesso!");
        System.out.println("Número da comanda: " + comanda.getId());
        System.out.println("Cliente: " + comanda.getCliente());
    }
    
    private void adicionarItemComanda() {
        System.out.println("\n--- ADICIONAR ITEM À COMANDA ---");
        
        System.out.print("Número da comanda: ");
        String comandaId = scanner.nextLine();
        
        System.out.print("Código de barras do produto: ");
        String codigoBarras = scanner.nextLine();
        
        System.out.print("Quantidade: ");
        int quantidade = scanner.nextInt();
        
        try {
            barController.adicionarItemComanda(comandaId, codigoBarras, quantidade);
            System.out.println("✓ Item adicionado com sucesso!");
        } catch (Exception e) {
            System.out.println("✗ Erro: " + e.getMessage());
        }
    }
    
    private void fecharComanda() {
        System.out.println("\n--- FECHAR COMANDA ---");
        
        System.out.print("Número da comanda: ");
        String comandaId = scanner.nextLine();
        
        try {
            double total = barController.fecharComanda(comandaId);
            System.out.printf("✓ Comanda fechada com sucesso!%n");
            System.out.printf("Total: R$ %.2f%n", total);
        } catch (Exception e) {
            System.out.println("✗ Erro: " + e.getMessage());
        }
    }
    
    private void listarProdutos() {
        List<ProdutoBar> produtos = barController.listarProdutosDisponiveis();
        
        System.out.println("\n--- PRODUTOS DISPONÍVEIS ---");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto disponível.");
        } else {
            produtos.forEach(p -> 
                System.out.printf("%s - R$ %.2f - Estoque: %d%n", 
                    p.getNome(), p.getPreco(), p.getQuantidadeEstoque()));
        }
    }
    
        private void listarComandasAbertas() {
        List<ComandaBar> comandas = barController.listarComandasAbertas();
        
        System.out.println("\n--- COMANDA ABERTAS ---");
        if (comandas.isEmpty()) {
            System.out.println("Nenhuma comanda aberta.");
        } else {
            comandas.forEach(c -> {
                System.out.printf("Comanda: %s | Cliente: %s | Itens: %d | Total: R$ %.2f%n",
                    c.getId(), c.getCliente(), c.getItens().size(), c.getTotal());
            });
        }
    }
}