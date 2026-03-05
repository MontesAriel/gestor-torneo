package com.example.torneo_futbol.controllers;

import com.example.torneo_futbol.models.Equipo;
import com.example.torneo_futbol.models.Torneo;
import com.example.torneo_futbol.repositories.EquipoRepository;
import com.example.torneo_futbol.repositories.JugadorRepository;
import com.example.torneo_futbol.repositories.TorneoRepository;
import com.example.torneo_futbol.services.TorneoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final TorneoRepository torneoRepository;
    private final EquipoRepository equipoRepository;
    private final JugadorRepository jugadorRepository;


    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("cantidadTorneos", torneoRepository.count());
        model.addAttribute("cantidadEquipos", equipoRepository.count());
        model.addAttribute("cantidadJugadores", jugadorRepository.count());

        return "admin/dashboard";
    }
}