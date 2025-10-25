package main.java.com.complexoesportivo.model.repositories;

import main.java.com.complexoesportivo.model.entities.MaterialEsportivo;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MaterialRepository {
    private List<MaterialEsportivo> materiais;
    private static MaterialRepository instance;
    
    private MaterialRepository() {
        this.materiais = new ArrayList<>();
        inicializarDados();
    }
    
    public static synchronized MaterialRepository getInstance() {
        if (instance == null) {
            instance = new MaterialRepository();
        }
        return instance;
    }
    
    private void inicializarDados() {
        // Initialize with sample data
        materiais.add(new MaterialEsportivo("Bola de Futebol", 10.0, 50.0));
        materiais.add(new MaterialEsportivo("Raquete de Tênis", 15.0, 100.0));
        materiais.add(new MaterialEsportivo("Rede de Vôlei", 5.0, 200.0));
        materiais.add(new MaterialEsportivo("Bola de Basquete", 8.0, 60.0));
        materiais.add(new MaterialEsportivo("Luva de Goleiro", 12.0, 80.0));
    }
    
    public Optional<MaterialEsportivo> buscarPorNome(String nome) {
        return materiais.stream()
                .filter(material -> material.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }
    
    public List<MaterialEsportivo> buscarTodos() {
        return new ArrayList<>(materiais);
    }
    
    public List<MaterialEsportivo> buscarDisponiveis() {
        return materiais.stream()
                .filter(material -> material.getQuantidadeDisponivel() > 0)
                .collect(Collectors.toList());
    }
    
    public void salvar(MaterialEsportivo material) {
        // Remove existing material with same name and add new one
        materiais.removeIf(m -> m.getNome().equalsIgnoreCase(material.getNome()));
        materiais.add(material);
    }
    
    public boolean atualizarEstoque(String nomeMaterial, int quantidade) {
        Optional<MaterialEsportivo> materialOpt = buscarPorNome(nomeMaterial);
        if (materialOpt.isPresent()) {
            MaterialEsportivo material = materialOpt.get();
            // In a real scenario, we would have more complex stock management
            return true;
        }
        return false;
    }
}