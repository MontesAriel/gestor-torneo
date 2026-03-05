package com.example.torneo_futbol.services;

import com.example.torneo_futbol.models.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    Usuario save(Usuario usuario);

    List<Usuario> findAll();

    Optional<Usuario> findById(Long id);

    Optional<Usuario> findByUsername(String username);

    void activarUsuario(Long id);

    void desactivarUsuario(Long id);

    void deleteById(Long id);
}