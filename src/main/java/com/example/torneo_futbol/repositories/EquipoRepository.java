package com.example.torneo_futbol.repositories;

import com.example.torneo_futbol.models.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EquipoRepository extends JpaRepository<Equipo, Long> {

    List<Equipo> findByTorneoIdAndActivoTrue(Long torneoId);
}