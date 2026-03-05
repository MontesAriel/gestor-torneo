package com.example.torneo_futbol.services;

import com.example.torneo_futbol.models.Torneo;

import java.util.List;
import java.util.Optional;

public interface TorneoService {

    Torneo save(Torneo torneo);

    List<Torneo> findAll();

    Optional<Torneo> findById(Long id);

    void deleteById(Long id);

    List<Torneo> findByUsuarioUsername(String username);
}