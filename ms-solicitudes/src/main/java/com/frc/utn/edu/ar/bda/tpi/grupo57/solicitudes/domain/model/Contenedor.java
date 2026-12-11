package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contenedor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contenedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long contenedorId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estado_contenedor_id", nullable = false)
    private EstadoContenedor estadoContenedor;

    private Double volumenM3;
    private Double pesoKg;
}
