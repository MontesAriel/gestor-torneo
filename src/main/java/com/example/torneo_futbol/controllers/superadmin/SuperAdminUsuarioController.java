package com.example.torneo_futbol.controllers.superadmin;

import com.example.torneo_futbol.models.Usuario;
import com.example.torneo_futbol.services.UsuarioService;
import com.example.torneo_futbol.services.RolService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/superadmin/usuarios")
@RequiredArgsConstructor
public class SuperAdminUsuarioController {

    private final UsuarioService usuarioService;
    private final RolService rolService;

    // LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.findAll());
        return "superadmin/usuarios";
    }

    // FORM NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", rolService.findAll());
        return "superadmin/usuario-form";
    }

    // EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Usuario usuario = usuarioService.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolService.findAll());

        return "superadmin/usuario-form";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Usuario usuario) {

        usuarioService.save(usuario);

        return "redirect:/superadmin/usuarios";
    }

    // ELIMINAR (soft delete)
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {

        usuarioService.desactivarUsuario(id);

        return "redirect:/superadmin/usuarios";
    }
}