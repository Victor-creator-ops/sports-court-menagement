package main.java.com.complexoesportivo.view.console;

import main.java.com.complexoesportivo.controller.MaterialController;
import main.java.com.complexoesportivo.model.entities.MaterialEsportivo;
import java.util.List;
import java.util.Scanner;

public class MaterialView {
    private MaterialController materialController;
    private Scanner scanner;
    
    public MaterialView() {
        this.materialController = new MaterialController();
        this.scanner = new Scanner(System.in);
    }
    
    public void exibirMenuMateriais() {
        while (true) {
            System.out.println("\n=== MENU MATERIAIS ESPORTIVOS ===");
            System.out.println("1. Listar Materiais Disponíveis");
            System.out.println("2. Alugar Material");
            System.out.println("3. Devolver Material");
            System.out.println("4. Calcular Valor de Aluguel");
            System.out.println("5. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            
            switch (opcao) {
                case 1:
                    listarMateriais();
                    break;
                case 2:
                    alugarMaterial();
                    break;
                case 3:
                    devolverMaterial();
                    break;
                case 4:
                    calcularValorAluguel();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private void listarMateriais() {
        List<MaterialEsportivo> materiais = materialController.listarMateriaisDisponiveis();
        
        System.out.println("\n--- MATERIAIS DISPONÍVEIS ---");
        if (materiais.isEmpty()) {
            System.out.println("Nenhum material disponível.");
        } else {
            materiais.forEach(System.out::println);
        }
    }
    
    private void alugarMaterial() {
        System.out.println("\n--- ALUGUEL DE MATERIAL ---");
        
        System.out.print("Nome do material: ");
        String nomeMaterial = scanner.nextLine();
        
        System.out.print("Quantidade: ");
        int quantidade = scanner.nextInt();
        
        try {
            MaterialEsportivo material = materialController.alugarMaterial(nomeMaterial, quantidade);
            System.out.println("✓ Material alugado com sucesso!");
            System.out.println("Material: " + material.getNome());
            System.out.println("Valor do aluguel: R$ " + material.getValorLocacao() + " por unidade");
            System.out.println("Caução: R$ " + material.getValorCaucao() + " por unidade");
        } catch (Exception e) {
            System.out.println("✗ Erro: " + e.getMessage());
        }
    }
    
    private void devolverMaterial() {
        System.out.println("\n--- DEVOLUÇÃO DE MATERIAL ---");
        
        System.out.print("Nome do material: ");
        String nomeMaterial = scanner.nextLine();
        
        System.out.print("Quantidade: ");
        int quantidade = scanner.nextInt();
        
        try {
            materialController.devolverMaterial(nomeMaterial, quantidade);
            System.out.println("✓ Material devolvido com sucesso!");
        } catch (Exception e) {
            System.out.println("✗ Erro: " + e.getMessage());
        }
    }
    
    private void calcularValorAluguel() {
        System.out.println("\n--- CÁLCULO DE VALOR DE ALUGUEL ---");
        
        System.out.print("Nome do material: ");
        String nomeMaterial = scanner.nextLine();
        
        System.out.print("Quantidade: ");
        int quantidade = scanner.nextInt();
        
        System.out.print("Horas de uso: ");
        int horas = scanner.nextInt();
        
        try {
            double valor = materialController.calcularValorAluguel(nomeMaterial, quantidade, horas);
            System.out.printf("✓ Valor total do aluguel: R$ %.2f%n", valor);
        } catch (Exception e) {
            System.out.println("✗ Erro: " + e.getMessage());
        }
    }
}