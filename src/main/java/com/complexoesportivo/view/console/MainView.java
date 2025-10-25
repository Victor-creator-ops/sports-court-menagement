package main.java.com.complexoesportivo.view.console;

import java.util.Scanner;

public class MainView {
    private Scanner scanner;
    private ReservaView reservaView;
    private MaterialView materialView;
    private BarView barView;
    private RelatorioView relatorioView;
    
    public MainView() {
        this.scanner = new Scanner(System.in);
        this.reservaView = new ReservaView();
        this.materialView = new MaterialView();
        this.barView = new BarView();
        this.relatorioView = new RelatorioView();
    }
    
    public void iniciar() {
        exibirBanner();
        
        while (true) {
            exibirMenuPrincipal();
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            
            switch (opcao) {
                case 1:
                    reservaView.exibirMenuReservas();
                    break;
                case 2:
                    materialView.exibirMenuMateriais();
                    break;
                case 3:
                    barView.exibirMenuBar();
                    break;
                case 4:
                    relatorioView.exibirMenuRelatorios();
                    break;
                case 5:
                    System.out.println("Saindo do sistema... Obrigado!");
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private void exibirBanner() {
        System.out.println("\n" +
            "╔══════════════════════════════════════════════════════════════╗\n" +
            "║                                                              ║\n" +
            "║         SISTEMA DE GESTÃO DE LOCAÇÃO DE QUADRAS              ║\n" +
            "║               E SERVIÇOS ASSOCIADOS                          ║\n" +
            "║                                                              ║\n" +
            "║                🏟️  🎾 🍹 📊 💰                               ║\n" +
            "║                                                              ║\n" +
            "╚══════════════════════════════════════════════════════════════╝\n");
    }
    
    private void exibirMenuPrincipal() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. 🏟️  Reservas de Quadras");
        System.out.println("2. 🎾 Materiais Esportivos");
        System.out.println("3. 🍹 Bar e PDV");
        System.out.println("4. 📊 Relatórios e Dashboard");
        System.out.println("5. ❌ Sair");
        System.out.print("Escolha uma opção: ");
    }
}