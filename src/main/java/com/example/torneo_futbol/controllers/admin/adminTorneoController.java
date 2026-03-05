package com.example.torneo_futbol.controllers.admin;

import com.example.torneo_futbol.models.Categoria;
import com.example.torneo_futbol.models.Torneo;
import com.example.torneo_futbol.models.Usuario;
import com.example.torneo_futbol.services.CategoriaService;
import com.example.torneo_futbol.services.EquipoService;
import com.example.torneo_futbol.services.TorneoService;
import com.example.torneo_futbol.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/torneos")
@RequiredArgsConstructor
public class adminTorneoController {

    private final TorneoService torneoService;
    private final CategoriaService categoriaService;
    private final EquipoService equipoService;
    private final UsuarioService usuarioService;

    @GetMapping
    public String listar(Model model,
                         @AuthenticationPrincipal UserDetails userDetails) {

        String username = userDetails.getUsername();

        model.addAttribute("torneos",
                torneoService.findByUsuarioUsername(username));

        return "admin/torneos";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("torneo", new Torneo());
        model.addAttribute("categorias", categoriaService.findAll());
        return "admin/torneo-form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Torneo torneo,
                          @AuthenticationPrincipal UserDetails userDetails) {

        Categoria categoria = categoriaService
                .findById(torneo.getCategoria().getId())
                .orElseThrow();

        torneo.setCategoria(categoria);

        Usuario usuario = usuarioService
                .findByUsername(userDetails.getUsername())
                .orElseThrow();

        torneo.setUsuario(usuario);

        torneoService.save(torneo);

        return "redirect:/admin/torneos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Torneo torneo = torneoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Torneo no encontrado"));

        model.addAttribute("torneo", torneo);
        model.addAttribute("categorias", categoriaService.findAll());

        return "admin/torneo-form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        torneoService.deleteById(id);
        return "redirect:/admin/torneos";
    }
}