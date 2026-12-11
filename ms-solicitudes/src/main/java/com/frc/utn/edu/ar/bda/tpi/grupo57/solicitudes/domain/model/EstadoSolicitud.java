package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "estado_solicitud")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoSolicitud {

    public static String EnBorrador = "EnBorrador";
    public static String Programada = "Programada";
    public static String EnTransito = "EnTransito";
    public static String Entregada = "Entregada";
    public static String Cancelada = "Cancelada";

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

    public boolean puedeAvanzarA(EstadoSolicitud estadoSolicitud) {
        if(getNombre().equals(EnBorrador)){
            return estadoSolicitud.getNombre().equals(Programada) ||  estadoSolicitud.getNombre().equals(Cancelada);
        }

        if(getNombre().equals(Programada)){
            return estadoSolicitud.getNombre().equals(EnTransito) ||  estadoSolicitud.getNombre().equals(Cancelada);
        }

        if(getNombre().equals(EnTransito)){
            return estadoSolicitud.getNombre().equals(Entregada) || estadoSolicitud.getNombre().equals(Cancelada);
        }

        // Cancelada y Entregada son estados finales!!
        return false;
    }
}
