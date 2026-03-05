package com.example.torneo_futbol.controllers;

import com.example.torneo_futbol.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class SuperAdminController {

    @GetMapping("/superadmin/dashboard")
    public String dashboard() {
        return "superadmin/dashboard";
    }

}