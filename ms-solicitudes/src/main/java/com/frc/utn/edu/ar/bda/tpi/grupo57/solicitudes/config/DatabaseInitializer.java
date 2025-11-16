package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.config;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Cliente;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.EstadoContenedor;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.EstadoSolicitud;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class DatabaseInitializer implements CommandLineRunner {

    private final ClienteService clienteService;
    private final EstadoSolicitudService estadoSolicitudService;
    private final EstadoContenedorService estadoContenedorService;

    @Override
    @Transactional
    public void run(String... args) {
        Cliente cliente1 = new Cliente("Juan", "Perez", "351001122", "UUID1");
        Cliente cliente2 = new Cliente("Pablo", "Gomez", "3574141414", "UUID2");

        clienteService.obtenerOCrear(cliente1);
        clienteService.obtenerOCrear(cliente2);

        EstadoSolicitud estadoSolicitudEnBorrador = new EstadoSolicitud(
                EstadoSolicitud.EnBorrador,
                "La solicitud está EN BORRADOR esperando confirmación del cliente."
        );

        EstadoSolicitud estadoSolicitudProgramada = new EstadoSolicitud(
                EstadoSolicitud.Programada,
                "La solicitud está PROGRAMADA para ser completada."
        );

        EstadoSolicitud estadoSolicitudEnTransito = new EstadoSolicitud(
                EstadoSolicitud.EnTransito,
                "La solicitud está EN TRANSITO al destino."
        );

        EstadoSolicitud estadoSolicitudEntregada = new EstadoSolicitud(
                EstadoSolicitud.Entregada,
                "La solicitud fue ENTREGADA en destino."
        );

        EstadoSolicitud estadoSolicitudCancelada = new EstadoSolicitud(
                EstadoSolicitud.Cancelada,
                "La solicitud fue CANCELADA por algún motivo externo."
        );

        estadoSolicitudService.obtenerOCrear(estadoSolicitudEnBorrador);
        estadoSolicitudService.obtenerOCrear(estadoSolicitudProgramada);
        estadoSolicitudService.obtenerOCrear(estadoSolicitudEnTransito);
        estadoSolicitudService.obtenerOCrear(estadoSolicitudCancelada);
        estadoSolicitudService.obtenerOCrear(estadoSolicitudEntregada);

        EstadoContenedor estadoContenedorEnBorrador = new EstadoContenedor(
                EstadoContenedor.EnBorrador,
                "El contenedor está EN BORRADOR, el cliente debe confirmar la solicitud."
        );

        EstadoContenedor estadoContenedorEnEspera = new EstadoContenedor(
                EstadoContenedor.EnEspera,
                "El contenedor está EN ESPERA de ser recogido en el origen."
        );

        EstadoContenedor estadoContenedorEnTransito = new EstadoContenedor(
                EstadoContenedor.EnTransito,
                "El contenedor está EN TRANSITO al destino."
        );

        EstadoContenedor estadoContenedorEnDeposito= new EstadoContenedor(
                EstadoContenedor.EnDeposito,
                "El contenedor está EN DEPOSITO esperando ser trasladado nuevamente."
        );

        EstadoContenedor estadoContenedorEntregado = new EstadoContenedor(
                EstadoContenedor.Entregado,
                "El contenedor fue ENTREGADO al cliente."
        );

        EstadoContenedor estadoContenedorExtraviado = new EstadoContenedor(
                EstadoContenedor.Cancelado,
                "El contenedor está CANCELADO porque sufrió un robo o perdida por mala logística."
        );

        estadoContenedorService.obtenerOCrear(estadoContenedorEnBorrador);
        estadoContenedorService.obtenerOCrear(estadoContenedorEnEspera);
        estadoContenedorService.obtenerOCrear(estadoContenedorEnTransito);
        estadoContenedorService.obtenerOCrear(estadoContenedorEnDeposito);
        estadoContenedorService.obtenerOCrear(estadoContenedorExtraviado);
        estadoContenedorService.obtenerOCrear(estadoContenedorEntregado);
    }
}