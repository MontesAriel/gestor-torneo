package com.example.torneo_futbol.controllers.superadmin;

import com.example.torneo_futbol.models.Categoria;
import com.example.torneo_futbol.models.Torneo;
import com.example.torneo_futbol.services.CategoriaService;
import com.example.torneo_futbol.services.EquipoService;
import com.example.torneo_futbol.services.TorneoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/superadmin/torneos")
@RequiredArgsConstructor
public class SuperAdminTorneoController {

    private final TorneoService torneoService;
    private final CategoriaService categoriaService;
    private final EquipoService equipoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("torneos", torneoService.findAll());
        return "superadmin/torneos";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("torneo", new Torneo());
        model.addAttribute("categorias", categoriaService.findAll());
        return "superadmin/torneo-form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Torneo torneo) {

        Categoria categoria = categoriaService
                .findById(torneo.getCategoria().getId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        torneo.setCategoria(categoria);

        torneoService.save(torneo);

        return "redirect:/superadmin/torneos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Torneo torneo = torneoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Torneo no encontrado"));

        model.addAttribute("torneo", torneo);
        model.addAttribute("categorias", categoriaService.findAll());

        return "superadmin/torneo-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        torneoService.deleteById(id);
        return "redirect:/superadmin/torneos";
    }
}