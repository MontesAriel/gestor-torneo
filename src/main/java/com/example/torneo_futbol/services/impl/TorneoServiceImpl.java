package com.example.torneo_futbol.services.impl;

import com.example.torneo_futbol.models.Torneo;
import com.example.torneo_futbol.repositories.TorneoRepository;
import com.example.torneo_futbol.services.TorneoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TorneoServiceImpl implements TorneoService {

    private final TorneoRepository torneoRepository;

    @Override
    public Torneo save(Torneo torneo) {
        return torneoRepository.save(torneo);
    }

    @Override
    public List<Torneo> findAll() {
        return torneoRepository.findAll();
    }

    @Override
    public Optional<Torneo> findById(Long id) {
        return torneoRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        torneoRepository.deleteById(id);
    }

    @Override
    public List<Torneo> findByUsuarioUsername(String username) {
        return torneoRepository.findByUsuarioUsername(username);
    }
}