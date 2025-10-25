package main.java.com.complexoesportivo.controller;

import main.java.com.complexoesportivo.model.services.FinanceiroService;
import java.time.LocalDate;

public class FinanceiroController {
    private FinanceiroService financeiroService;
    
    public FinanceiroController() {
        this.financeiroService = new FinanceiroService();
    }
    
    public void registrarVenda(double valor, String descricao, String tipo) {
        financeiroService.registrarVenda(valor, descricao, tipo);
    }
    
    public double calcularReceitaDiaria(LocalDate data) {
        return financeiroService.calcularReceitaDiaria(data);
    }
    
    public double calcularReceitaMensal(int mes, int ano) {
        return financeiroService.calcularReceitaMensal(mes, ano);
    }
    
    public double calcularTicketMedio() {
        return financeiroService.calcularTicketMedio();
    }
    
    public double calcularOcupacaoMedia() {
        return financeiroService.calcularOcupacaoMedia();
    }
    
    public FinanceiroService.RelatorioFinanceiro gerarRelatorioDiario(LocalDate data) {
        return financeiroService.gerarRelatorioDiario(data);
    }
}