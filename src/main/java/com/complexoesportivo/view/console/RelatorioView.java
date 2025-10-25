package main.java.com.complexoesportivo.view.console;

import main.java.com.complexoesportivo.controller.FinanceiroController;
import main.java.com.complexoesportivo.controller.RelatorioController;
import main.java.com.complexoesportivo.model.services.FinanceiroService;
import main.java.com.complexoesportivo.model.services.RelatorioService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Scanner;

public class RelatorioView {
    private RelatorioController relatorioController;
    private FinanceiroController financeiroController;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter;
    
    public RelatorioView() {
        this.relatorioController = new RelatorioController();
        this.financeiroController = new FinanceiroController();
        this.scanner = new Scanner(System.in);
        this.dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    }
    
    public void exibirMenuRelatorios() {
        while (true) {
            System.out.println("\n=== MENU RELATÓRIOS ===");
            System.out.println("1. Relatório de Ocupação");
            System.out.println("2. Relatório Financeiro Diário");
            System.out.println("3. Receita por Linha de Serviço");
            System.out.println("4. Curva ABC de Produtos/Serviços");
            System.out.println("5. Dashboard Completo");
            System.out.println("6. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            
            switch (opcao) {
                case 1:
                    gerarRelatorioOcupacao();
                    break;
                case 2:
                    gerarRelatorioFinanceiro();
                    break;
                case 3:
                    gerarReceitaPorLinha();
                    break;
                case 4:
                    gerarCurvaABC();
                    break;
                case 5:
                    exibirDashboard();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private void gerarRelatorioOcupacao() {
        System.out.println("\n--- RELATÓRIO DE OCUPAÇÃO ---");
        
        System.out.print("Data início (dd/MM/yyyy): ");
        String dataInicioStr = scanner.nextLine();
        LocalDate dataInicio = LocalDate.parse(dataInicioStr, dateFormatter);
        
        System.out.print("Data fim (dd/MM/yyyy): ");
        String dataFimStr = scanner.nextLine();
        LocalDate dataFim = LocalDate.parse(dataFimStr, dateFormatter);
        
        try {
            RelatorioService.RelatorioOcupacao relatorio = 
                relatorioController.gerarRelatorioOcupacao(dataInicio, dataFim);
            
            System.out.println("\n=== RELATÓRIO DE OCUPAÇÃO ===");
            System.out.println("Período: " + dataInicio.format(dateFormatter) + " a " + dataFim.format(dateFormatter));
            System.out.println("Total de Reservas: " + relatorio.getTotalReservas());
            System.out.println("Reservas com Check-in: " + relatorio.getReservasComCheckin());
            System.out.printf("Taxa de Ocupação: %.2f%%%n", relatorio.getTaxaOcupacao());
            
        } catch (Exception e) {
            System.out.println("✗ Erro ao gerar relatório: " + e.getMessage());
        }
    }
    
    private void gerarRelatorioFinanceiro() {
        System.out.println("\n--- RELATÓRIO FINANCEIRO DIÁRIO ---");
        
        System.out.print("Data (dd/MM/yyyy): ");
        String dataStr = scanner.nextLine();
        LocalDate data = LocalDate.parse(dataStr, dateFormatter);
        
        try {
            FinanceiroService.RelatorioFinanceiro relatorio = 
                financeiroController.gerarRelatorioDiario(data);
            
            System.out.println("\n=== RELATÓRIO FINANCEIRO ===");
            System.out.println("Data: " + data.format(dateFormatter));
            System.out.printf("Receita do Dia: R$ %.2f%n", relatorio.getReceita());
            System.out.println("Total de Transações: " + relatorio.getTotalTransacoes());
            System.out.printf("Ticket Médio: R$ %.2f%n", relatorio.getTicketMedio());
            
        } catch (Exception e) {
            System.out.println("✗ Erro ao gerar relatório: " + e.getMessage());
        }
    }
    
    private void gerarReceitaPorLinha() {
        System.out.println("\n--- RECEITA POR LINHA DE SERVIÇO ---");
        
        try {
            Map<String, Double> receitaPorLinha = relatorioController.gerarReceitaPorLinha();
            
            System.out.println("\n=== RECEITA POR LINHA ===");
            double total = receitaPorLinha.values().stream().mapToDouble(Double::doubleValue).sum();
            
            receitaPorLinha.forEach((linha, valor) -> {
                double percentual = (valor / total) * 100;
                System.out.printf("%s: R$ %.2f (%.1f%%)%n", linha, valor, percentual);
            });
            
            System.out.printf("TOTAL: R$ %.2f%n", total);
            
        } catch (Exception e) {
            System.out.println("✗ Erro ao gerar relatório: " + e.getMessage());
        }
    }
    
    private void gerarCurvaABC() {
        System.out.println("\n--- CURVA ABC ===");
        
        try {
            Map<String, Long> curvaABC = relatorioController.gerarCurvaABC();
            
            System.out.println("\n=== CURVA ABC - FREQUÊNCIA DE USO ===");
            long total = curvaABC.values().stream().mapToLong(Long::longValue).sum();
            
            curvaABC.entrySet().stream()
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                .forEach(entry -> {
                    double percentual = (entry.getValue().doubleValue() / total) * 100;
                    System.out.printf("%s: %d reservas (%.1f%%)%n", 
                        entry.getKey(), entry.getValue(), percentual);
                });
                
        } catch (Exception e) {
            System.out.println("✗ Erro ao gerar relatório: " + e.getMessage());
        }
    }
    
    private void exibirDashboard() {
        System.out.println("\n=== DASHBOARD COMPLETO ===");
        
        try {
            // Dados do dashboard
            double ocupacaoMedia = financeiroController.calcularOcupacaoMedia();
            double ticketMedio = financeiroController.calcularTicketMedio();
            double receitaHoje = financeiroController.calcularReceitaDiaria(LocalDate.now());
            
            System.out.println("📊 DASHBOARD EM TEMPO REAL");
            System.out.println("==========================");
            System.out.printf("📈 Ocupação Média: %.1f%%%n", ocupacaoMedia);
            System.out.printf("💰 Ticket Médio: R$ %.2f%n", ticketMedio);
            System.out.printf("💵 Receita de Hoje: R$ %.2f%n", receitaHoje);
            System.out.printf("📅 Data: %s%n", LocalDate.now().format(dateFormatter));
            
            // Métricas adicionais
            Map<String, Double> receitaPorLinha = relatorioController.gerarReceitaPorLinha();
            System.out.println("\n📋 RECEITA POR SERVIÇO:");
            receitaPorLinha.forEach((servico, valor) -> 
                System.out.printf("   %s: R$ %.2f%n", servico, valor));
                
        } catch (Exception e) {
            System.out.println("✗ Erro ao exibir dashboard: " + e.getMessage());
        }
    }
}