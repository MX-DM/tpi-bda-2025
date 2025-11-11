package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cliente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clienteId;

    @Column(length = 50, nullable = false)
    private String nombre;

    @Column(length = 50, nullable = false)
    private String apellido;

    @Column(length = 20, nullable = false)
    private String telefono;

    @Column(name = "keycloak_id", nullable = false, unique = true, length = 60)
    private String keycloakId;

    public Cliente(String nombre, String apellido, String telefono, String keycloakId) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.keycloakId = keycloakId;
    }
}