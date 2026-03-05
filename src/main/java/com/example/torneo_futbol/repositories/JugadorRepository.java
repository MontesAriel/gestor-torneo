package com.example.torneo_futbol.repositories;

import com.example.torneo_futbol.models.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    List<Jugador> findByEquipoId(Long equipoId);

    List<Jugador> findByActivoTrue();

}