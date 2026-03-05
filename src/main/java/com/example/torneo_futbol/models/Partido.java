package com.example.torneo_futbol.models;

import com.example.torneo_futbol.enums.EstadoPartido;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Partido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean tablaActualizada = false;
    private LocalDateTime fecha;

    private Integer golesLocal;
    private Integer golesVisitante;

    @Enumerated(EnumType.STRING)
    private EstadoPartido estado;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "torneo_id")
    private Torneo torneo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipo_local_id")
    private Equipo equipoLocal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipo_visitante_id")
    private Equipo equipoVisitante;
}