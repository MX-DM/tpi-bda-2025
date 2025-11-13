package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "ruta")
public class Ruta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer cantidadTramos;

    @Column(nullable = false)
    private Integer cantidadDepositos;

    @OneToMany(mappedBy = "ruta", cascade = CascadeType.ALL)
    private List<Tramo> tramos = new ArrayList<>();

    @Column(name="distancia_total_km")
    private Double distanciaTotalKm;

    @Column(name="tiempo_estimado_total_minutos")
    private Integer tiempoEstimadoTotalMinutos;

    @Column(name="costo_estimado_total")
    private BigDecimal costoEstimadoTotal;

    @Column(name="peso_contenedor_kg")
    private Double pesoContenedorKg;

    @Column(name="volumen_contenedor_m3")
    private Double volumenContenedorM3;
}

