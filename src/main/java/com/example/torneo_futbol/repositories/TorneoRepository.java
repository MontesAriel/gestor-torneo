package com.example.torneo_futbol.repositories;

import com.example.torneo_futbol.models.Torneo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TorneoRepository extends JpaRepository<Torneo, Long> {

    List<Torneo> findByActivoTrue();

    List<Torneo> findByUsuarioUsername(String username);
}