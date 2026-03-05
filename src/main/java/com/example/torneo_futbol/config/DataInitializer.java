package com.example.torneo_futbol.config;

import com.example.torneo_futbol.models.Rol;
import com.example.torneo_futbol.models.Usuario;
import com.example.torneo_futbol.repositories.RolRepository;
import com.example.torneo_futbol.repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(RolRepository rolRepository,
                               UsuarioRepository usuarioRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {

            // Buscar rol SUPERADMIN
            Rol superAdminRole = rolRepository.findByNombre("ROLE_SUPERADMIN")
                    .orElseThrow(() -> new RuntimeException("Rol SUPERADMIN no encontrado"));

            // Crear usuario superadmin si no existe
            if (usuarioRepository.findByUsername("superadmin").isEmpty()) {

                Usuario superAdmin = Usuario.builder()
                        .username("superadmin")
                        .password(passwordEncoder.encode("1234"))
                        .nombre("Ariel Montes")
                        .email("montesarieel@gmail.com")
                        .dni("39407794")
                        .celular("1153394887")
                        .activo(true)
                        .rol(superAdminRole)
                        .build();

                usuarioRepository.save(superAdmin);

                System.out.println("Superadmin creado");
            }

        };
    }
}