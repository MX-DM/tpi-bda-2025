package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "estado_contenedor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoContenedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long estadoContenedorId;

    @Column(length = 20, nullable = false)
    private String nombre;

    @Column(length = 150)
    private String descripcion;
}
