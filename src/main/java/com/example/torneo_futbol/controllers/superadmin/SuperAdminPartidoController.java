package com.example.torneo_futbol.controllers.superadmin;

import com.example.torneo_futbol.enums.EstadoPartido;
import com.example.torneo_futbol.models.Partido;
import com.example.torneo_futbol.services.PartidoService;
import com.example.torneo_futbol.services.TorneoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/superadmin/torneos/{torneoId}/partidos")
@RequiredArgsConstructor
public class SuperAdminPartidoController {

    private final PartidoService partidoService;
    private final TorneoService torneoService;

    // EDITAR FORM
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long torneoId,
                         @PathVariable Long id,
                         org.springframework.ui.Model model) {

        Partido partido = partidoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Partido no encontrado"));

        model.addAttribute("torneo",
                torneoService.findById(torneoId).orElseThrow());

        model.addAttribute("partido", partido);

        return "superadmin/partido-form";
    }

    // GUARDAR EDICIÓN
    @PostMapping("/guardar")
    public String guardar(@PathVariable Long torneoId,
                          @ModelAttribute Partido partidoForm) {

        Partido partido = partidoService.findById(partidoForm.getId())
                .orElseThrow(() -> new RuntimeException("Partido no encontrado"));

        EstadoPartido estadoAnterior = partido.getEstado();

        partido.setFecha(partidoForm.getFecha());
        partido.setGolesLocal(partidoForm.getGolesLocal());
        partido.setGolesVisitante(partidoForm.getGolesVisitante());
        partido.setEstado(partidoForm.getEstado());

        partidoService.actualizarPartido(partido);

        // 🔥 SOLO si cambió de NO FINALIZADO a FINALIZADO
        if (estadoAnterior != EstadoPartido.FINALIZADO &&
                partido.getEstado() == EstadoPartido.FINALIZADO) {

            partidoService.finalizarPartido(partido.getId());
        }

        return "redirect:/superadmin/torneos/" + torneoId + "/equipos";
    }

    // INICIAR
    @GetMapping("/iniciar/{id}")
    public String iniciar(@PathVariable Long torneoId,
                          @PathVariable Long id) {

        partidoService.iniciarPartido(id);

        return "redirect:/superadmin/torneos/" + torneoId + "/equipos";
    }

    // FINALIZAR
    @GetMapping("/finalizar/{id}")
    public String finalizar(@PathVariable Long torneoId,
                            @PathVariable Long id) {

        partidoService.finalizarPartido(id);

        return "redirect:/superadmin/torneos/" + torneoId + "/equipos";
    }

    // ELIMINAR LÓGICO
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long torneoId,
                           @PathVariable Long id) {

        Partido partido = partidoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Partido no encontrado"));

        partido.setEstado(EstadoPartido.SUSPENDIDO);

        partidoService.actualizarPartido(partido);

        return "redirect:/superadmin/torneos/" + torneoId + "/equipos";
    }
}