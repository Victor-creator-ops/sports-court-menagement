package main.java.com.complexoesportivo.model.services;

import main.java.com.complexoesportivo.model.entities.MaterialEsportivo;
import main.java.com.complexoesportivo.model.repositories.MaterialRepository;
import java.util.List;
import java.util.Optional;

public class MaterialService {
    private MaterialRepository materialRepository;
    
    public MaterialService() {
        this.materialRepository = MaterialRepository.getInstance();
    }
    
    public MaterialEsportivo alugarMaterial(String nomeMaterial, int quantidade) {
        Optional<MaterialEsportivo> materialOpt = materialRepository.buscarPorNome(nomeMaterial);
        
        if (materialOpt.isPresent()) {
            MaterialEsportivo material = materialOpt.get();
            if (material.getQuantidadeDisponivel() >= quantidade) {
                material.alugar(quantidade);
                materialRepository.salvar(material);
                return material;
            } else {
                throw new IllegalStateException("Quantidade indisponível para aluguel. Disponível: " + 
                                               material.getQuantidadeDisponivel());
            }
        }
        throw new IllegalArgumentException("Material não encontrado: " + nomeMaterial);
    }
    
    public void devolverMaterial(String nomeMaterial, int quantidade) {
        Optional<MaterialEsportivo> materialOpt = materialRepository.buscarPorNome(nomeMaterial);
        
        if (materialOpt.isPresent()) {
            MaterialEsportivo material = materialOpt.get();
            material.devolver(quantidade);
            materialRepository.salvar(material);
        } else {
            throw new IllegalArgumentException("Material não encontrado: " + nomeMaterial);
        }
    }
    
    public List<MaterialEsportivo> listarMateriaisDisponiveis() {
        return materialRepository.buscarDisponiveis();
    }
    
    public List<MaterialEsportivo> listarTodosMateriais() {
        return materialRepository.buscarTodos();
    }
    
    public double calcularValorAluguel(String nomeMaterial, int quantidade, int horas) {
        Optional<MaterialEsportivo> materialOpt = materialRepository.buscarPorNome(nomeMaterial);
        if (materialOpt.isPresent()) {
            return materialOpt.get().getValorLocacao() * quantidade * horas;
        }
        throw new IllegalArgumentException("Material não encontrado: " + nomeMaterial);
    }
}