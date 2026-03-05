package com.example.torneo_futbol.services;

import com.example.torneo_futbol.models.Partido;

import java.util.List;
import java.util.Optional;

public interface PartidoService {

    Partido crearPartido(Partido partido);

    List<Partido> findAll();

    Optional<Partido> findById(Long id);

    void iniciarPartido(Long partidoId);

    void finalizarPartido(Long partidoId);

    Partido actualizarPartido(Partido partido);

    void registrarGol(Long partidoId, Long jugadorId, Integer minuto);

    List<Partido> findProximos();

    List<Partido> findFinalizados();

    List<Partido> findByTorneoId(Long torneoId);
}