package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tramo")
public class Tramo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ruta_id", nullable = false)
    private Ruta ruta;

    @ManyToOne
    @JoinColumn(name = "tipo_tramo_id", nullable = false)
    private TipoTramo tipoTramo;

    @ManyToOne
    @JoinColumn(name = "transportista_id", nullable = false)
    private Transportista transportista;

    @ManyToOne
    @JoinColumn(name = "camion_dominio", nullable = false)
    private Camion camion;

    @Column(nullable = false)
    private Double costoAproximado;

    @Column(nullable = false)
    private LocalDateTime fechaHoraInicioEstimada;

    @Column
    private LocalDateTime fechaHoraFinEstimada;

    @OneToMany(mappedBy = "tramo", cascade = CascadeType.ALL)
    private List<HistorialEstadoTramo> historialEstados = new ArrayList<>();
}

