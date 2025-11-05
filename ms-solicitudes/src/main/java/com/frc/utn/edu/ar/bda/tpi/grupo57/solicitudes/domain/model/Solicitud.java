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

    @Column(name = "ruta_id", nullable = false)
    private Long rutaId;

    private Double costoReal;
    private Double costoEstimado;

    private LocalDateTime fechaCreacion;

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFinEstimada;
    private LocalDateTime fechaHoraFin;

    @Column(length = 100)
    private String notas;

    public boolean puedeAvanzarA(String nuevoEstado) {
        String actual = estadoSolicitud.getNombre();
        return switch (actual) {
            case "Pendiente" -> List.of("En proceso", "Cancelada").contains(nuevoEstado);
            case "En proceso" -> List.of("Finalizada", "Cancelada").contains(nuevoEstado);
            default -> false;
        };
    }
}
