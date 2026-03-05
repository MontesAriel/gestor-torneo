package com.example.torneo_futbol.services;

import com.example.torneo_futbol.models.Equipo;

import java.util.List;
import java.util.Optional;

public interface EquipoService {

    Equipo save(Equipo equipo);

    List<Equipo> findAll();

    List<Equipo> findByTorneoIdAndActivoTrue(Long torneoId);

    Optional<Equipo> findById(Long id);

    void deleteById(Long id);
}