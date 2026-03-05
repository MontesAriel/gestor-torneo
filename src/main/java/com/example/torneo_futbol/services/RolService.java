package com.example.torneo_futbol.services;

import com.example.torneo_futbol.models.Rol;

import java.util.List;
import java.util.Optional;

public interface RolService {

    Rol save(Rol rol);

    List<Rol> findAll();

    Optional<Rol> findById(Long id);

    Optional<Rol> findByNombre(String nombre);

    void deleteById(Long id);
}