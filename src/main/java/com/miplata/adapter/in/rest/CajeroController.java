package com.miplata.adapter.in.rest;

import com.miplata.application.dto.*;
import com.miplata.application.port.in.CajeroUseCase;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cajero")
@RequiredArgsConstructor
public class CajeroController {

    private final CajeroUseCase cajeroUseCase;

    @GetMapping("/cuentas/{id}/saldo")
    public ResponseEntity<SaldoResponse> consultarSaldo(
            @PathVariable UUID id) {
        return ResponseEntity.ok(cajeroUseCase.consultarSaldo(id));
    }

    @GetMapping("/cuentas/{id}/movimientos")
    public ResponseEntity<List<MovimientoDto>> movimientos(
            @PathVariable UUID id) {
        return ResponseEntity.ok(
                cajeroUseCase.obtenerMovimientos(id));
    }

    @PostMapping("/cuentas/{id}/consignar")
    public ResponseEntity<Void> consignar(
            @PathVariable UUID id,
            @RequestParam @Positive BigDecimal monto) {
        cajeroUseCase.consignar(id, monto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/cuentas/{id}/retirar")
    public ResponseEntity<RetiroResponse> retirar(
            @PathVariable UUID id,
            @RequestParam @Positive BigDecimal monto) {
        return ResponseEntity.ok(cajeroUseCase.retirar(id, monto));
    }

    @PostMapping("/cuentas/{origenId}/transferir/{destinoId}")
    public ResponseEntity<TransferenciaResponse> transferir(
            @PathVariable UUID origenId,
            @PathVariable UUID destinoId,
            @RequestParam @Positive BigDecimal monto) {
        return ResponseEntity.ok(
                cajeroUseCase.transferir(origenId, destinoId, monto));
    }

    @PostMapping("/tarjetas/{id}/comprar")
    public ResponseEntity<CompraResponse> comprar(
            @PathVariable UUID id,
            @RequestParam @Positive BigDecimal monto,
            @RequestParam int cuotas) {
        return ResponseEntity.ok(
                cajeroUseCase.comprarConCredito(id, monto, cuotas));
    }
}