package com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.controller;

import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.dto.ClienteDTO;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.domain.model.Cliente;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security.ClienteSecurity;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.security.SecurityExpressions;
import com.frc.utn.edu.ar.bda.tpi.grupo57.solicitudes.services.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PreAuthorize(SecurityExpressions.ADMIN_OR_OPERADOR)
    @GetMapping
    public List<ClienteDTO> listarClientes() {
        return clienteService.obtenerTodos();
    }

    @PreAuthorize(SecurityExpressions.CLIENTE_ONLY)
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> obtenerClientePorId(@PathVariable Long id, Authentication authentication) {
        System.out.println(authentication.getPrincipal());
        clienteService.isOwner(id, authentication);
        return ResponseEntity.ok(clienteService.obtenerPorId(id));
    }

    @PreAuthorize(SecurityExpressions.CLIENTE_ONLY)
    @PostMapping
    public ResponseEntity<ClienteDTO> crearCliente(@RequestBody Cliente cliente, Authentication authentication) {
        String keycloakId = authentication.getName(); // el "sub" del JWT
        System.out.println("Keycloak ID: " + keycloakId);
        cliente.setKeycloakId(keycloakId);

        ClienteDTO dto = clienteService.convertirEnClienteDTO(clienteService.obtenerOCrear(cliente));
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PreAuthorize(SecurityExpressions.CLIENTE_ONLY)
    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> modificarCliente(@RequestBody Cliente cliente, @PathVariable Long id, Authentication authentication) {
        clienteService.isOwner(id ,authentication);
        return ResponseEntity.ok(clienteService.modificarCliente(cliente, id));
    }

}
