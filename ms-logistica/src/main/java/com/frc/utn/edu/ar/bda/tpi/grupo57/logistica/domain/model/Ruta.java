package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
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
}

