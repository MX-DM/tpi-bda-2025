package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "historial_estado_tramo")
public class HistorialEstadoTramo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tramo_id", nullable = false)
    private Tramo tramo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoTramo estado;

    private LocalDateTime fechaHoraInicio;

    private LocalDateTime fechaHoraFin;

    private String observacion;
}
