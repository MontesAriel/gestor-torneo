package com.example.torneo_futbol.services.impl;

import com.example.torneo_futbol.enums.EstadoPartido;
import com.example.torneo_futbol.models.*;
import com.example.torneo_futbol.repositories.*;
import com.example.torneo_futbol.services.PartidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PartidoServiceImpl implements PartidoService {

    private final PartidoRepository partidoRepository;
    private final JugadorRepository jugadorRepository;
    private final GolRepository golRepository;
    private final TablaPosicionesRepository tablaRepository;

    @Override
    public Partido crearPartido(Partido partido) {

        if (partido.getId() == null) {
            partido.setEstado(EstadoPartido.PROGRAMADO);
            partido.setGolesLocal(0);
            partido.setGolesVisitante(0);
        }

        return partidoRepository.save(partido);
    }

    @Override
    public Partido actualizarPartido(Partido partido) {
        return partidoRepository.save(partido);
    }

    @Override
    public List<Partido> findAll() {
        return partidoRepository.findAll();
    }

    @Override
    public Optional<Partido> findById(Long id) {
        return partidoRepository.findById(id);
    }

    @Override
    public void iniciarPartido(Long partidoId) {
        Partido partido = getPartido(partidoId);
        partido.setEstado(EstadoPartido.EN_CURSO);
        partidoRepository.save(partido);
    }

    @Override
    public void finalizarPartido(Long partidoId) {

        Partido partido = getPartido(partidoId);

        if (!partido.isTablaActualizada()) {
            actualizarTabla(partido);
            partido.setTablaActualizada(true);
        }

        partido.setEstado(EstadoPartido.FINALIZADO);

        partidoRepository.save(partido);
    }

    @Override
    public void registrarGol(Long partidoId, Long jugadorId, Integer minuto) {

        Partido partido = getPartido(partidoId);

        if (partido.getEstado() != EstadoPartido.EN_CURSO) {
            throw new RuntimeException("El partido no está en curso");
        }

        Jugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        // Crear gol
        Gol gol = Gol.builder()
                .minuto(minuto)
                .partido(partido)
                .jugador(jugador)
                .build();

        golRepository.save(gol);

        // Sumar goles según equipo
        if (jugador.getEquipo().getId().equals(partido.getEquipoLocal().getId())) {
            partido.setGolesLocal(partido.getGolesLocal() + 1);
        } else {
            partido.setGolesVisitante(partido.getGolesVisitante() + 1);
        }

        partidoRepository.save(partido);
    }

    private Partido getPartido(Long id) {
        return partidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partido no encontrado"));
    }

    private void actualizarTabla(Partido partido) {

        TablaPosiciones local = tablaRepository
                .findByTorneoIdAndEquipoId(
                        partido.getTorneo().getId(),
                        partido.getEquipoLocal().getId())
                .orElseThrow(() -> new RuntimeException("Tabla local no encontrada"));

        TablaPosiciones visitante = tablaRepository
                .findByTorneoIdAndEquipoId(
                        partido.getTorneo().getId(),
                        partido.getEquipoVisitante().getId())
                .orElseThrow(() -> new RuntimeException("Tabla visitante no encontrada"));

        int golesLocal = partido.getGolesLocal();
        int golesVisitante = partido.getGolesVisitante();

        actualizarEstadisticas(local, golesLocal, golesVisitante);
        actualizarEstadisticas(visitante, golesVisitante, golesLocal);

        tablaRepository.save(local);
        tablaRepository.save(visitante);
    }

    private void actualizarEstadisticas(TablaPosiciones tabla, int golesFavor, int golesContra) {

        tabla.setJugados(tabla.getJugados() + 1);
        tabla.setGolesFavor(tabla.getGolesFavor() + golesFavor);
        tabla.setGolesContra(tabla.getGolesContra() + golesContra);
        tabla.setDiferenciaGol(tabla.getGolesFavor() - tabla.getGolesContra());

        if (golesFavor > golesContra) {
            tabla.setGanados(tabla.getGanados() + 1);
            tabla.setPuntos(tabla.getPuntos() + 3);
        } else if (golesFavor == golesContra) {
            tabla.setEmpatados(tabla.getEmpatados() + 1);
            tabla.setPuntos(tabla.getPuntos() + 1);
        } else {
            tabla.setPerdidos(tabla.getPerdidos() + 1);
        }
    }

    @Override
    public List<Partido> findProximos() {
        return partidoRepository
                .findByEstadoOrderByFechaAsc(EstadoPartido.PROGRAMADO);
    }

    @Override
    public List<Partido> findFinalizados() {
        return partidoRepository
                .findByEstadoOrderByFechaDesc(EstadoPartido.FINALIZADO);
    }

    @Override
    public List<Partido> findByTorneoId(Long torneoId) {
        return partidoRepository.findByTorneoId(torneoId);
    }
}