package main.java.com.complexoesportivo.model.repositories;

import main.java.com.complexoesportivo.model.entities.Quadra;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class QuadraRepository {
    private List<Quadra> quadras;
    private static QuadraRepository instance;
    
    private QuadraRepository() {
        this.quadras = new ArrayList<>();
        inicializarDados();
    }
    
    public static synchronized QuadraRepository getInstance() {
        if (instance == null) {
            instance = new QuadraRepository();
        }
        return instance;
    }
    
    private void inicializarDados() {
        // Initialize with sample data
        quadras.add(new Quadra("Q01", "Futebol Society", 120.0));
        quadras.add(new Quadra("Q02", "Tênis", 80.0));
        quadras.add(new Quadra("Q03", "Vôlei", 60.0));
        quadras.add(new Quadra("Q04", "Basquete", 70.0));
        quadras.add(new Quadra("Q05", "Futsal", 90.0));
    }
    
    public Optional<Quadra> buscarPorId(String id) {
        return quadras.stream()
                .filter(quadra -> quadra.getId().equals(id))
                .findFirst();
    }
    
    public List<Quadra> buscarTodas() {
        return new ArrayList<>(quadras);
    }
    
    public List<Quadra> buscarPorTipo(String tipo) {
        return quadras.stream()
                .filter(quadra -> quadra.getTipo().equalsIgnoreCase(tipo))
                .collect(Collectors.toList());
    }
    
    public List<Quadra> buscarDisponiveis() {
        return quadras.stream()
                .filter(Quadra::isDisponivel)
                .collect(Collectors.toList());
    }
    
    public void salvar(Quadra quadra) {
        // Remove existing quadra with same ID and add new one
        quadras.removeIf(q -> q.getId().equals(quadra.getId()));
        quadras.add(quadra);
    }
    
    public boolean existePorId(String id) {
        return quadras.stream().anyMatch(quadra -> quadra.getId().equals(id));
    }
    
    public void remover(String id) {
        quadras.removeIf(quadra -> quadra.getId().equals(id));
    }
}