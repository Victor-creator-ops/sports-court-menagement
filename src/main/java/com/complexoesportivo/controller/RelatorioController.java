package main.java.com.complexoesportivo.controller;

import main.java.com.complexoesportivo.model.services.RelatorioService;
import java.time.LocalDate;
import java.util.Map;

public class RelatorioController {
    private RelatorioService relatorioService;
    
    public RelatorioController() {
        this.relatorioService = new RelatorioService();
    }
    
    public RelatorioService.RelatorioOcupacao gerarRelatorioOcupacao(LocalDate dataInicio, LocalDate dataFim) {
        return relatorioService.gerarRelatorioOcupacao(dataInicio, dataFim);
    }
    
    public Map<String, Double> gerarReceitaPorLinha() {
        return relatorioService.gerarReceitaPorLinha();
    }
    
    public Map<String, Long> gerarCurvaABC() {
        return relatorioService.gerarCurvaABC();
    }
}