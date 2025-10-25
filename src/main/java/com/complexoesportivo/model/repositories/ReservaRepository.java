package main.java.com.complexoesportivo.model.repositories;

import main.java.com.complexoesportivo.model.entities.Reserva;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ReservaRepository {
    private List<Reserva> reservas;
    private static ReservaRepository intancia;

    private ReservaRepository() {
        this.reservas = new ArrayList<>();
    }

    public static synchronized ReservaRepository getIntancia() {
        if (intancia == null) {
            intancia = new ReservaRepository();
        }
        return intancia;
    }

    public void salvar(Reserva reserva) {
        reservas.add(reserva);
    }

    public Optional<Reserva> buscarPorId(String id) {
        return reservas.stream()
                .filter(reserva -> reserva.getId().equals(id))
                .findFirst();
    }

    public List<Reserva> buscarPorQuadraEPeriodo(String quadraId, LocalDateTime inicio, LocalDateTime fim) {
        return reservas.stream()
                .filter(reserva -> reserva.getQuadra().getId().equals(quadraId))
                .filter(reserva -> {
                    LocalDateTime reservaInicio = reserva.getDataHora();
                    LocalDateTime reservaFim = reservaInicio.plusHours(reserva.getDuracaoHoras());
                    return (reservaInicio.isBefore(fim) && reservaFim.isAfter(inicio));
                })
                .collect(Collectors.toList());
    }

    public List<Reserva> buscarTodas() {
        return new ArrayList<>(reservas);
    }

    public List<Reserva> buscarPorCliente(String cliente) {
        return reservas.stream()
                .filter(reserva -> reserva.getCliente().equalsIgnoreCase(cliente))
                .collect(Collectors.toList());
    }
}