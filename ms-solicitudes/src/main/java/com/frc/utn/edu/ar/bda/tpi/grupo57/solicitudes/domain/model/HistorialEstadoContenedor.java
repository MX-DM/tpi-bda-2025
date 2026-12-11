package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "historial_estado_contenedor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistorialEstadoContenedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long historialEstadoId;

    @ManyToOne
    @JoinColumn(name = "contenedor_id", nullable = false)
    private Contenedor contenedor;

    @ManyToOne
    @JoinColumn(name = "estado_contenedor_id", nullable = false)
    private EstadoContenedor estadoContenedor;

    @Column
    private LocalDateTime fechaInicio;

    @Column
    private LocalDateTime fechaFin;
}
