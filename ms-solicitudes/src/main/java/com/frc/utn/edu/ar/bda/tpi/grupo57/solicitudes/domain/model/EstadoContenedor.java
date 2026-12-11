package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "estado_contenedor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoContenedor {
    public static String EnBorrador = "EnBorrador";
    public static String EnEspera = "EnEspera";
    public static String EnTransito = "EnTransito";
    public static String EnDeposito = "EnDeposito";
    public static String Entregado = "Entregado";
    public static String Cancelado = "Cancelado";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long estadoContenedorId;

    @Column(length = 20, nullable = false)
    private String nombre;

    @Column(length = 150)
    private String descripcion;

    public EstadoContenedor(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public boolean puedeAvanzarA(EstadoContenedor estadoContenedor) {
        if(getNombre().equals(EnBorrador)) {
            return estadoContenedor.getNombre().equals(EnEspera) || estadoContenedor.getNombre().equals(Cancelado);
        }

        if(getNombre().equals(EnEspera)){
            return estadoContenedor.getNombre().equals(EnTransito) ||  estadoContenedor.getNombre().equals(Cancelado);
        }

        if(getNombre().equals(EnTransito)){
            return estadoContenedor.getNombre().equals(EnDeposito) ||  estadoContenedor.getNombre().equals(Cancelado) || estadoContenedor.getNombre().equals(Entregado);
        }

        if(getNombre().equals(EnDeposito)){
            return estadoContenedor.getNombre().equals(EnTransito) || estadoContenedor.getNombre().equals(Cancelado);
        }

        // Cancelado y Entregado son estados finales

        return false;
    }
}
