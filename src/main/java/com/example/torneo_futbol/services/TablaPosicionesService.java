package com.example.torneo_futbol.services;

import com.example.torneo_futbol.models.TablaPosiciones;
import java.util.List;

public interface TablaPosicionesService {

    List<TablaPosiciones> findByTorneoOrdenado(Long torneoId);

}