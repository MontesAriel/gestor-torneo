package com.example.torneo_futbol.services.impl;

import com.example.torneo_futbol.models.Equipo;
import com.example.torneo_futbol.repositories.EquipoRepository;
import com.example.torneo_futbol.services.EquipoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EquipoServiceImpl implements EquipoService {

    private final EquipoRepository equipoRepository;

    @Override
    public Equipo save(Equipo equipo) {
        return equipoRepository.save(equipo);
    }

    @Override
    public List<Equipo> findAll() {
        return equipoRepository.findAll();
    }

    @Override
    public List<Equipo> findByTorneoIdAndActivoTrue(Long torneoId) {
        return equipoRepository.findByTorneoIdAndActivoTrue(torneoId);
    }

    @Override
    public Optional<Equipo> findById(Long id) {
        return equipoRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        equipoRepository.deleteById(id);
    }
}