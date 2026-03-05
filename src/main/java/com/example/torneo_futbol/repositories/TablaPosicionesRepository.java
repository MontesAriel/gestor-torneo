package com.example.torneo_futbol.repositories;

import com.example.torneo_futbol.models.TablaPosiciones;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TablaPosicionesRepository extends JpaRepository<TablaPosiciones, Long> {

    List<TablaPosiciones> findByTorneoIdOrderByPuntosDesc(Long torneoId);

    Optional<TablaPosiciones> findByTorneoIdAndEquipoId(Long torneoId, Long equipoId);

    List<TablaPosiciones> findByTorneoIdOrderByPuntosDescDiferenciaGolDesc(Long torneoId);
}