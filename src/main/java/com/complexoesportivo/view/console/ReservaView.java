package main.java.com.complexoesportivo.view.console;

import main.java.com.complexoesportivo.controller.ReservaController;
import main.java.com.complexoesportivo.model.entities.Reserva;
import main.java.com.complexoesportivo.view.dto.ReservaDTO;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class ReservaView {
    private ReservaController reservaController;
    private Scanner scanner;
    private DateTimeFormatter formatter;
    
    public ReservaView() {
        this.reservaController = new ReservaController();
        this.scanner = new Scanner(System.in);
        this.formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    }
    
    public void exibirMenuReservas() {
        while (true) {
            System.out.println("\n=== MENU RESERVAS ===");
            System.out.println("1. Nova Reserva");
            System.out.println("2. Consultar Disponibilidade");
            System.out.println("3. Listar Reservas");
            System.out.println("4. Processar Check-in");
            System.out.println("5. Cancelar Reserva");
            System.out.println("6. Voltar");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            
            switch (opcao) {
                case 1:
                    fazerReserva();
                    break;
                case 2:
                    consultarDisponibilidade();
                    break;
                case 3:
                    listarReservas();
                    break;
                case 4:
                    processarCheckin();
                    break;
                case 5:
                    cancelarReserva();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
    
    private void fazerReserva() {
        System.out.println("\n--- NOVA RESERVA ---");
        
        System.out.print("Nome do cliente: ");
        String cliente = scanner.nextLine();
        
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("ID da quadra: ");
        String quadraId = scanner.nextLine();
        
        System.out.print("Data e hora (dd/MM/yyyy HH:mm): ");
        String dataHoraStr = scanner.nextLine();
        LocalDateTime dataHora = LocalDateTime.parse(dataHoraStr, formatter);
        
        System.out.print("Duração (horas): ");
        int duracao = scanner.nextInt();
        
        try {
            Reserva reserva = reservaController.fazerReserva(cliente, quadraId, dataHora, duracao, telefone, email);
            System.out.println("✓ Reserva realizada com sucesso! ID: " + reserva.getId());
        } catch (Exception e) {
            System.out.println("✗ Erro: " + e.getMessage());
        }
    }
    
    private void consultarDisponibilidade() {
        System.out.print("ID da quadra: ");
        String quadraId = scanner.nextLine();
        
        System.out.print("Data e hora (dd/MM/yyyy HH:mm): ");
        String dataHoraStr = scanner.nextLine();
        LocalDateTime dataHora = LocalDateTime.parse(dataHoraStr, formatter);
        
        System.out.print("Duração (horas): ");
        int duracao = scanner.nextInt();
        scanner.nextLine();
        
        boolean disponivel = reservaController.verificarDisponibilidade(quadraId, dataHora, duracao);
        System.out.println("Quadra " + (disponivel ? "✓ DISPONÍVEL" : "✗ INDISPONÍVEL"));
    }
    
    private void listarReservas() {
        List<Reserva> reservas = reservaController.listarReservas();
        
        System.out.println("\n--- LISTA DE RESERVAS ---");
        if (reservas.isEmpty()) {
            System.out.println("Nenhuma reserva encontrada.");
        } else {
            reservas.forEach(this::exibirReserva);
        }
    }
    
    private void exibirReserva(Reserva reserva) {
        String status = reserva.isCancelada() ? "CANCELADA" : 
                       reserva.isCheckinRealizado() ? "CHECK-IN REALIZADO" : "CONFIRMADA";
        
        System.out.printf("ID: %s | Cliente: %s | Quadra: %s | %s | R$ %.2f | %s%n",
                reserva.getId(),
                reserva.getCliente(),
                reserva.getQuadra().getTipo(),
                reserva.getDataHora().format(formatter),
                reserva.getValorTotal(),
                status);
    }
    
    private void processarCheckin() {
        System.out.print("ID da reserva: ");
        String reservaId = scanner.nextLine();
        
        try {
            reservaController.processarCheckin(reservaId);
            System.out.println("✓ Check-in processado com sucesso!");
        } catch (Exception e) {
            System.out.println("✗ Erro: " + e.getMessage());
        }
    }
    
    private void cancelarReserva() {
        System.out.print("ID da reserva: ");
        String reservaId = scanner.nextLine();
        
        try {
            reservaController.cancelarReserva(reservaId);
            System.out.println("✓ Reserva cancelada com sucesso!");
        } catch (Exception e) {
            System.out.println("✗ Erro: " + e.getMessage());
        }
    }
}