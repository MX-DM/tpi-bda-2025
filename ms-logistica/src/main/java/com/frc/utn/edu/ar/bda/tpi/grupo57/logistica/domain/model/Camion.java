package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "camion")
public class Camion {

    @Id
    @Column(length = 7)
    private String dominio;

    @Column(nullable = false)
    private boolean disponible;

    @Column(nullable = false)
    private Double capacidadPesoKg;

    @Column(nullable = false)
    private Double capacidadVolumenM3;

    @Column(nullable = false)
    private Double costoBaseKm;

    @Column(nullable = false)
    private Double consumoPromedioLxKm;

    // Relaciones
    @OneToMany(mappedBy = "camion")
    private List<Tramo> tramos = new ArrayList<>();
}

