package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.exception.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class NotFoundController {

    @RequestMapping("/**")
    public ResponseEntity<ErrorResponseDTO> handleUnknownRequest() {
        ErrorResponseDTO error = new ErrorResponseDTO(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Ruta no encontrada",
                "",
                "/"
        );
        // Potencialmente loguear este error
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}