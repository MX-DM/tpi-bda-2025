package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "estado_solicitud")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoSolicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long estadoSolicitudId;

    @Column(length = 50, nullable = false)
    private String nombre;

    @Column(length = 150)
    private String descripcion;

    public EstadoSolicitud(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
}
