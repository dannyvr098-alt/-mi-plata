package com.miplata.adapter.in.rest;

import com.miplata.application.dto.*;
import com.miplata.application.port.in.ClienteUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteUseCase clienteUseCase;

    @PostMapping("/registro")
    public ResponseEntity<ClienteResponse> registrar(
            @Valid @RequestBody RegistroClienteRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clienteUseCase.registrar(req));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(clienteUseCase.login(req));
    }

    @PutMapping("/cambiar-password")
    public ResponseEntity<Void> cambiarPassword(
            @Valid @RequestBody CambioPasswordRequest req) {
        clienteUseCase.cambiarPassword(req);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{clienteId}/cuentas")
    public ResponseEntity<CuentaResponse> abrirCuenta(
            @PathVariable UUID clienteId,
            @Valid @RequestBody AbrirCuentaRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clienteUseCase.abrirCuenta(clienteId, req));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> listar() {
        return ResponseEntity.ok(clienteUseCase.listarTodos());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        clienteUseCase.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/desbloquear")
    public ResponseEntity<Void> desbloquear(@PathVariable UUID id) {
        clienteUseCase.desbloquearCliente(id);
        return ResponseEntity.ok().build();
    }
}