package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "transportista")
@AllArgsConstructor
@NoArgsConstructor
public class Transportista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String nombre;

    @Column(nullable = false, length = 40)
    private String apellido;

    @Column(length = 20)
    private String telefono;

    @Column(length = 60)
    private String keycloakId;

    @OneToMany(mappedBy = "transportista")
    private List<Tramo> tramos = new ArrayList<>();
}

