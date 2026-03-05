package com.example.torneo_futbol.repositories;

import com.example.torneo_futbol.enums.EstadoPartido;
import com.example.torneo_futbol.models.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PartidoRepository extends JpaRepository<Partido, Long> {

    List<Partido> findByTorneoId(Long torneoId);

    List<Partido> findByEstadoOrderByFechaAsc(EstadoPartido estado);

    List<Partido> findByEstadoOrderByFechaDesc(EstadoPartido estado);

    @Query("SELECT p FROM Partido p JOIN FETCH p.torneo")
    List<Partido> findAllConTorneo();
}