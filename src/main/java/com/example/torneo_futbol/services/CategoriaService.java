package com.example.torneo_futbol.services;

import com.example.torneo_futbol.models.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaService {

    Categoria save(Categoria categoria);

    List<Categoria> findAll();

    Optional<Categoria> findById(Long id);

    void deleteById(Long id);
}