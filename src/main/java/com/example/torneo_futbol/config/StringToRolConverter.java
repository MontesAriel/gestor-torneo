package com.example.torneo_futbol.config;

import com.example.torneo_futbol.models.Rol;
import com.example.torneo_futbol.services.RolService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StringToRolConverter implements Converter<String, Rol> {

    private final RolService rolService;

    @Override
    public Rol convert(String source) {

        if (source == null || source.isEmpty()) {
            return null;
        }

        return rolService.findById(Long.parseLong(source))
                .orElse(null);
    }
}