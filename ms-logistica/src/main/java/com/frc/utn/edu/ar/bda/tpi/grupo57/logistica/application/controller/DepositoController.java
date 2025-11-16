package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.application.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.dto.TramoDepositoDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.mapper.TramoMapper;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service.DepositoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/depositos")
@RequiredArgsConstructor
public class DepositoController {

    private final DepositoService depositoService;

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping("/{depositoId}/contenedores-en-espera")
    public ResponseEntity<List<TramoDepositoDTO>> obtenerContenedores(@PathVariable Long depositoId) {
        var tramos = depositoService.obtenerContenedoresEnDeposito(depositoId)
                .stream()
                .map(TramoMapper::toDepositoDTO)
                .toList();
        return ResponseEntity.ok(tramos);
    }
}
