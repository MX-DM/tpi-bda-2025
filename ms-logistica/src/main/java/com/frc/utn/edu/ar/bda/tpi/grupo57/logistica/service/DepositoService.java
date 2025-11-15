package com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.service;

import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.domain.model.Tramo;
import com.frc.utn.edu.ar.bda.tpi.grupo57.logistica.repository.TramoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepositoService {

    private final TramoRepository tramoRepository;

    public List<Tramo> obtenerContenedoresEnDeposito(Long depositoId) {
        return tramoRepository.findTramosDisponiblesEnDeposito(depositoId);
    }
}
