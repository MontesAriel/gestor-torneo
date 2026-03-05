package com.example.torneo_futbol.controllers.usuario;

import com.example.torneo_futbol.models.Partido;
import com.example.torneo_futbol.models.TablaPosiciones;
import com.example.torneo_futbol.models.Torneo;
import com.example.torneo_futbol.services.PartidoService;
import com.example.torneo_futbol.services.TablaPosicionesService;
import com.example.torneo_futbol.services.TorneoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/usuario")
@RequiredArgsConstructor
@Slf4j
public class UsuarioController {

    private final PartidoService partidoService;
    private final TorneoService torneoService;
    private final TablaPosicionesService tablaPosicionesService;

    @GetMapping("/")
    public String index(Model model) {

        List<Torneo> torneos = torneoService.findAll();
        log.info("Torneos encontrados: {}", torneos.size());

        Map<Long, List<TablaPosiciones>> tablas = new HashMap<>();

        for (Torneo torneo : torneos) {

            List<TablaPosiciones> tabla =
                    tablaPosicionesService.findByTorneoOrdenado(torneo.getId());

            log.info("Tabla torneo {} -> {} equipos", torneo.getNombre(), tabla.size());

            tablas.put(torneo.getId(), tabla);
        }

        List<Partido> proximos = partidoService.findProximos();
        List<Partido> resultados = partidoService.findFinalizados();

        log.info("Partidos próximos: {}", proximos.size());
        log.info("Partidos finalizados: {}", resultados.size());

        proximos.forEach(p ->
                log.info("Proximo: {} vs {}",
                        p.getEquipoLocal().getNombre(),
                        p.getEquipoVisitante().getNombre())
        );

        resultados.forEach(p ->
                log.info("Resultado: {} {} - {} {}",
                        p.getEquipoLocal().getNombre(),
                        p.getGolesLocal(),
                        p.getGolesVisitante(),
                        p.getEquipoVisitante().getNombre())
        );

        model.addAttribute("torneos", torneos);
        model.addAttribute("tablas", tablas);
        model.addAttribute("proximos", proximos);
        model.addAttribute("resultados", resultados);

        return "index";
    }

    @GetMapping("/torneo/{id}")
    public String verTabla(@PathVariable Long id, Model model) {

        Torneo torneo = torneoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Torneo no encontrado"));

        List<TablaPosiciones> tabla = tablaPosicionesService.findByTorneoOrdenado(id);

        log.info("Mostrando tabla del torneo {}", torneo.getNombre());

        tabla.forEach(t ->
                log.info("{} - {} pts", t.getEquipo().getNombre(), t.getPuntos())
        );

        model.addAttribute("torneo", torneo);
        model.addAttribute("tabla", tabla);

        return "usuario/tabla";
    }

}