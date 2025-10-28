package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "historial_estado_tramo")
public class HistorialEstadoTramo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tramo_id", nullable = false)
    private Tramo tramo;

    @ManyToOne
    @JoinColumn(name = "estado_tramo_id", nullable = false)
    private EstadoTramo estadoTramo;

    @Column(nullable = false)
    private LocalDateTime fechaHoraInicio;

    @Column
    private LocalDateTime fechaHoraFin;
}

