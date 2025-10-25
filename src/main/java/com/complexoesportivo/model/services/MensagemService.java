package main.java.com.complexoesportivo.model.services;

import main.java.com.complexoesportivo.model.entities.Reserva;
import java.util.List;

public class MensagemService {
    
    public void enviarConfirmacaoReserva(Reserva reserva) {
        String mensagem = String.format(
            "✅ Confirmação de Reserva\n" +
            "Olá %s!\n" +
            "Sua reserva foi confirmada:\n" +
            "🏟️  Quadra: %s\n" +
            "📅 Data: %s\n" +
            "⏰ Horário: %d horas\n" +
            "💰 Valor: R$ %.2f\n" +
            "ID da reserva: %s\n\n" +
            "Agradecemos pela preferência!",
            reserva.getCliente(),
            reserva.getQuadra().getTipo(),
            reserva.getDataHora().toString(),
            reserva.getDuracaoHoras(),
            reserva.getValorTotal(),
            reserva.getId()
        );
        
        System.out.println("📧 ENVIANDO EMAIL:");
        System.out.println(mensagem);
        System.out.println("Para: " + reserva.getEmailCliente());
        System.out.println("----------------------------------------");
        
        // Simular envio de SMS
        String sms = String.format(
            "Reserva confirmada: %s - %s - R$ %.2f. ID: %s",
            reserva.getQuadra().getTipo(),
            reserva.getDataHora().toString(),
            reserva.getValorTotal(),
            reserva.getId()
        );
        
        System.out.println("📱 ENVIANDO SMS:");
        System.out.println(sms);
        System.out.println("Para: " + reserva.getTelefoneCliente());
        System.out.println("----------------------------------------");
    }
    
    public void enviarLembreteReserva(Reserva reserva) {
        String mensagem = String.format(
            "🔔 Lembrete de Reserva\n" +
            "Olá %s!\n" +
            "Lembramos que você tem uma reserva agendada para amanhã:\n" +
            "🏟️  Quadra: %s\n" +
            "📅 Data: %s\n" +
            "⏰ Horário: %d horas\n\n" +
            "Esperamos por você!",
            reserva.getCliente(),
            reserva.getQuadra().getTipo(),
            reserva.getDataHora().toString(),
            reserva.getDuracaoHoras()
        );
        
        System.out.println("📧 ENVIANDO LEMBRETE:");
        System.out.println(mensagem);
        System.out.println("Para: " + reserva.getEmailCliente());
        System.out.println("----------------------------------------");
    }
    
    public void enviarAlertaChuva(List<Reserva> reservas) {
        System.out.println("🌧️  ENVIANDO ALERTA DE CHUVA:");
        
        for (Reserva reserva : reservas) {
            String mensagem = String.format(
                "🌧️  Alerta Meteorológico\n" +
                "Olá %s!\n" +
                "Há previsão de chuva para o horário da sua reserva:\n" +
                "🏟️  Quadra: %s\n" +
                "📅 Data: %s\n\n" +
                "Entre em contato conosco para reagendamento.\n" +
                "Telefone: (11) 9999-9999",
                reserva.getCliente(),
                reserva.getQuadra().getTipo(),
                reserva.getDataHora().toString()
            );
            
            System.out.println(mensagem);
            System.out.println("Para: " + reserva.getEmailCliente());
            System.out.println("----------------------------------------");
        }
    }
    
    public void enviarAvisoCancelamento(Reserva reserva, String motivo) {
        String mensagem = String.format(
            "❌ Reserva Cancelada\n" +
            "Olá %s!\n" +
            "Sua reserva foi cancelada:\n" +
            "🏟️  Quadra: %s\n" +
            "📅 Data: %s\n" +
            "💰 Valor: R$ %.2f\n" +
            "📝 Motivo: %s\n\n" +
            "ID da reserva: %s",
            reserva.getCliente(),
            reserva.getQuadra().getTipo(),
            reserva.getDataHora().toString(),
            reserva.getValorTotal(),
            motivo,
            reserva.getId()
        );
        
        System.out.println("📧 ENVIANDO AVISO DE CANCELAMENTO:");
        System.out.println(mensagem);
        System.out.println("Para: " + reserva.getEmailCliente());
        System.out.println("----------------------------------------");
    }
}