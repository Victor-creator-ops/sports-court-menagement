package main.java.com.complexoesportivo.controller;

import main.java.com.complexoesportivo.model.entities.MaterialEsportivo;
import main.java.com.complexoesportivo.model.services.MaterialService;
import java.util.List;

public class MaterialController {
    private MaterialService materialService;
    
    public MaterialController() {
        this.materialService = new MaterialService();
    }
    
    public MaterialEsportivo alugarMaterial(String nomeMaterial, int quantidade) {
        try {
            return materialService.alugarMaterial(nomeMaterial, quantidade);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao alugar material: " + e.getMessage());
        }
    }
    
    public void devolverMaterial(String nomeMaterial, int quantidade) {
        try {
            materialService.devolverMaterial(nomeMaterial, quantidade);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao devolver material: " + e.getMessage());
        }
    }
    
    public List<MaterialEsportivo> listarMateriaisDisponiveis() {
        return materialService.listarMateriaisDisponiveis();
    }
    
    public List<MaterialEsportivo> listarTodosMateriais() {
        return materialService.listarTodosMateriais();
    }
    
    public double calcularValorAluguel(String nomeMaterial, int quantidade, int horas) {
        try {
            return materialService.calcularValorAluguel(nomeMaterial, quantidade, horas);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao calcular valor: " + e.getMessage());
        }
    }
}