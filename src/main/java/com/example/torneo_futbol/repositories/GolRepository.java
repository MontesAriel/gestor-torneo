package com.example.torneo_futbol.repositories;

import com.example.torneo_futbol.models.Gol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GolRepository extends JpaRepository<Gol, Long> {

    List<Gol> findByPartidoId(Long partidoId);

}