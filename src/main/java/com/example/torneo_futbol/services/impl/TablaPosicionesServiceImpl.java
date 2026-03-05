package com.example.torneo_futbol.services.impl;

import com.example.torneo_futbol.models.TablaPosiciones;
import com.example.torneo_futbol.repositories.TablaPosicionesRepository;
import com.example.torneo_futbol.services.TablaPosicionesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TablaPosicionesServiceImpl implements TablaPosicionesService {

    private final TablaPosicionesRepository tablaRepository;

    @Override
    public List<TablaPosiciones> findByTorneoOrdenado(Long torneoId) {

        return tablaRepository
                .findByTorneoIdOrderByPuntosDescDiferenciaGolDesc(torneoId);

    }
}