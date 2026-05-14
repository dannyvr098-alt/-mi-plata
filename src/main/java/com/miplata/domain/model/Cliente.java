package com.miplata.domain.model;

import com.miplata.domain.enums.EstadoCliente;
import com.miplata.domain.exception.CredencialesInvalidasException;
import com.miplata.domain.exception.CuentaBloqueadaException;
import lombok.Builder;
import lombok.Getter;
import java.util.*;

@Getter
@Builder
public class Cliente {

    private static final int MAX_INTENTOS = 3;

    private final UUID id;
    private final String cedula;
    private final String nombreCompleto;
    private final String celular;
    private final String username;
    private String passwordHash;
    private EstadoCliente estado;
    private int intentosFallidos;

    @Builder.Default
    private List<Cuenta> cuentas = new ArrayList<>();

    public void autenticar(String passwordHashIngresado) {
        if (estado == EstadoCliente.BLOQUEADO)
            throw new CuentaBloqueadaException(
                    "Cliente bloqueado por exceso de intentos fallidos.");

        if (!this.passwordHash.equals(passwordHashIngresado)) {
            this.intentosFallidos++;
            if (this.intentosFallidos >= MAX_INTENTOS) {
                this.estado = EstadoCliente.BLOQUEADO;
                throw new CuentaBloqueadaException(
                        "Cuenta bloqueada tras 3 intentos fallidos.");
            }
            throw new CredencialesInvalidasException(
                    "Contraseña incorrecta. Intentos restantes: "
                            + (MAX_INTENTOS - intentosFallidos));
        }
        this.intentosFallidos = 0;
    }

    public void cambiarPassword(String hashActual, String hashNuevo) {
        autenticar(hashActual);
        this.passwordHash = hashNuevo;
    }

    public void desbloquear() {
        this.estado = EstadoCliente.ACTIVO;
        this.intentosFallidos = 0;
    }

    public int getIntentosRestantes() {
        return Math.max(0, MAX_INTENTOS - intentosFallidos);
    }

    public List<Cuenta> getCuentas() {
        return Collections.unmodifiableList(cuentas);
    }

    public void agregarCuenta(Cuenta cuenta) {
        this.cuentas.add(cuenta);
    }
}