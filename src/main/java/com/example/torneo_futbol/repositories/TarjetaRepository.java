package com.example.torneo_futbol.repositories;

import com.example.torneo_futbol.models.Tarjeta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TarjetaRepository extends JpaRepository<Tarjeta, Long> {

    List<Tarjeta> findByPartidoId(Long partidoId);

}