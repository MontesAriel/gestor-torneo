package com.example.torneo_futbol.controllers.superadmin;

import com.example.torneo_futbol.models.Equipo;
import com.example.torneo_futbol.models.Partido;
import com.example.torneo_futbol.models.TablaPosiciones;
import com.example.torneo_futbol.models.Torneo;
import com.example.torneo_futbol.repositories.PartidoRepository;
import com.example.torneo_futbol.repositories.TablaPosicionesRepository;
import com.example.torneo_futbol.services.EquipoService;
import com.example.torneo_futbol.services.TorneoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/superadmin/torneos/{torneoId}/equipos")
@RequiredArgsConstructor
public class SuperAdminEquipoController {

    private final EquipoService equipoService;
    private final TorneoService torneoService;
    private final TablaPosicionesRepository tablaPosicionesRepository;
    private final PartidoRepository partidoRepository;

    // LISTAR EQUIPOS
    @GetMapping
    public String listar(@PathVariable Long torneoId, Model model) {

        Torneo torneo = torneoService.findById(torneoId)
                .orElseThrow(() -> new RuntimeException("Torneo no encontrado"));

        model.addAttribute("torneo", torneo);
        model.addAttribute("equipos", equipoService.findByTorneoIdAndActivoTrue(torneoId));

        model.addAttribute("tabla",
                tablaPosicionesRepository.findByTorneoIdOrderByPuntosDesc(torneoId));

        model.addAttribute("partidos",
                partidoRepository.findByTorneoId(torneoId));

        return "superadmin/equipos";
    }

    // FORM NUEVO
    @GetMapping("/nuevo")
    public String nuevo(@PathVariable Long torneoId, Model model) {

        Torneo torneo = torneoService.findById(torneoId)
                .orElseThrow(() -> new RuntimeException("Torneo no encontrado"));

        Equipo equipo = new Equipo();
        equipo.setTorneo(torneo);

        model.addAttribute("torneo", torneo);
        model.addAttribute("equipo", equipo);

        return "superadmin/equipo-form";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@PathVariable Long torneoId,
                          @ModelAttribute Equipo equipo) {

        Torneo torneo = torneoService.findById(torneoId)
                .orElseThrow(() -> new RuntimeException("Torneo no encontrado"));

        equipo.setTorneo(torneo);

        equipoService.save(equipo);

        inicializarTorneoSiCorresponde(torneoId);

        return "redirect:/superadmin/torneos/" + torneoId + "/equipos";
    }

    private void inicializarTorneoSiCorresponde(Long torneoId) {

        List<Equipo> equiposActivos =
                equipoService.findByTorneoIdAndActivoTrue(torneoId);

        // Necesitamos mínimo 2 equipos
        if (equiposActivos.size() < 2) {
            return;
        }

        // Verificar si ya existe tabla de posiciones
        if (!tablaPosicionesRepository.findByTorneoIdOrderByPuntosDesc(torneoId).isEmpty()) {
            return; // ya está creada
        }

        Torneo torneo = torneoService.findById(torneoId).orElseThrow();

        // 🔥 Crear tabla de posiciones inicial
        for (Equipo equipo : equiposActivos) {

            TablaPosiciones tabla = TablaPosiciones.builder()
                    .torneo(torneo)
                    .equipo(equipo)
                    .jugados(0)
                    .ganados(0)
                    .empatados(0)
                    .perdidos(0)
                    .golesFavor(0)
                    .golesContra(0)
                    .diferenciaGol(0)
                    .puntos(0)
                    .build();

            tablaPosicionesRepository.save(tabla);
        }

        // 🔥 Crear partidos (todos contra todos simple)
        for (int i = 0; i < equiposActivos.size(); i++) {
            for (int j = i + 1; j < equiposActivos.size(); j++) {

                Partido partido = Partido.builder()
                        .torneo(torneo)
                        .equipoLocal(equiposActivos.get(i))
                        .equipoVisitante(equiposActivos.get(j))
                        .fecha(java.time.LocalDateTime.now().plusDays(1))
                        .estado(com.example.torneo_futbol.enums.EstadoPartido.PROGRAMADO)
                        .build();

                partidoRepository.save(partido);
            }
        }
    }

    // EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long torneoId,
                         @PathVariable Long id,
                         Model model) {

        Equipo equipo = equipoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));

        model.addAttribute("torneo", equipo.getTorneo());
        model.addAttribute("equipo", equipo);

        return "superadmin/equipo-form";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long torneoId,
                           @PathVariable Long id) {

        Equipo equipo = equipoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));

        equipo.setActivo(false);

        equipoService.save(equipo);

        return "redirect:/superadmin/torneos/" + torneoId + "/equipos";
    }
}