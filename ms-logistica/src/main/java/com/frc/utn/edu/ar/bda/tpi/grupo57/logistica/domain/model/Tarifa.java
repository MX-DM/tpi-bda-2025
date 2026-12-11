package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "tarifa")
@AllArgsConstructor
@NoArgsConstructor
public class Tarifa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double precioCombustibleLitro;

    @Column(nullable = false)
    private Double precioKmPorKg;

    @Column(nullable = false)
    private Double precioKmPorM3;

    @Column(nullable = false)
    private LocalDate fechaVigenciaInicio;

    @Column(nullable = false)
    private LocalDate fechaVigenciaFin;

    @Column(nullable = false)
    private Double precioPorTramo;
}

