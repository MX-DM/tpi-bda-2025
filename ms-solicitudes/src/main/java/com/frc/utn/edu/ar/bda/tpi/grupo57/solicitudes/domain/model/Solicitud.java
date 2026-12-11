package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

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

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "contenedor_id", nullable = false)
    private Contenedor contenedor;

    @Column(name = "ubicacion_origen_id", nullable = false)
    private Long ubicacionOrigenId;

    @Column(name = "ubicacion_destino_id", nullable = false)
    private Long ubicacionDestinoId;

    @Column(name = "ruta_id", nullable = true)
    private Long rutaId;

    @Column(name = "costo_real", nullable = true)
    private Double costoReal;

    @Column(name = "costo_estimado", nullable = true)
    private Double costoEstimado;

    @Column(name = "tiempo_estimado_segundos")
    private Integer tiempoEstimadoSegundos;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_inicio")
    private LocalDateTime fechaHoraInicio;

    @Column(name = "fecha_fin_estimada")
    private LocalDateTime fechaHoraFinEstimada;

    @Column(name = "tiempo_real_segundos")
    private Integer tiempoRealSegundos;

    @Column(name = "fecha_fin_real")
    private LocalDateTime fechaHoraFin;

    @Column(length = 100)
    private String notas;
}
