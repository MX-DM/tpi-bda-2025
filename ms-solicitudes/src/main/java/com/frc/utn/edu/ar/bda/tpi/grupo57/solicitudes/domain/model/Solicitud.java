package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "solicitud")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long solicitudId;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estado_solicitud_id", nullable = false)
    private EstadoSolicitud estadoSolicitud;

    @ManyToOne
    @JoinColumn(name = "contenedor_id", nullable = false)
    private Contenedor contenedor;

    @Column(name = "ubicacion_origen_id", nullable = false)
    private Integer ubicacionOrigenId;

    @Column(name = "ubicacion_destino_id", nullable = false)
    private Integer ubicacionDestinoId;

    private Double costoReal;
    private Double costoEstimado;

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFinEstimada;
    private LocalDateTime fechaHoraFin;

    @Column(length = 100)
    private String notas;
}
