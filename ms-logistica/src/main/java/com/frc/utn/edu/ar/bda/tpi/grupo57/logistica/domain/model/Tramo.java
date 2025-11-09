package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "tramo")
public class Tramo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ruta_id", nullable = false)
    private Ruta ruta;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoTramo tipoTramo;

    @ManyToOne
    @JoinColumn(name = "transportista_id", nullable = false)
    private Transportista transportista;

    @ManyToOne
    @JoinColumn(name = "camion_dominio", nullable = false)
    private Camion camion;

    @Column(nullable = false)
    private LocalDateTime fechaHoraInicioEstimada;

    @Column
    private LocalDateTime fechaHoraFinEstimada;

    @OneToMany(mappedBy = "tramo", cascade = CascadeType.ALL)
    private List<HistorialEstadoTramo> historialEstados = new ArrayList<>();

    @Column(name="distancia_km")
    private Double distanciaKm;

    @Column(name="tiempo_estimado_minutos")
    private Integer tiempoEstimadoMinutos;

    @Column(name="estadia_dias") // 0 si no hay estadía
    private Integer estadiaDias;

    @Column(name="costo_estimado")
    private BigDecimal costoEstimado;

    @ManyToOne
    @JoinColumn(name="ubicacion_origen_id")
    private Ubicacion origen;

    @ManyToOne
    @JoinColumn(name="ubicacion_destino_id")
    private Ubicacion destino;

}

