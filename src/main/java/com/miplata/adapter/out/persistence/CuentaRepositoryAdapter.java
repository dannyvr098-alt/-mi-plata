package com.miplata.adapter.out.persistence;

import com.miplata.application.port.out.CuentaRepositoryPort;
import com.miplata.domain.model.Cuenta;
import com.miplata.infrastructure.persistence.mapper.CuentaMapper;
import com.miplata.infrastructure.persistence.repository.CuentaJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CuentaRepositoryAdapter implements CuentaRepositoryPort {

    private final CuentaJpaRepository jpa;
    private final CuentaMapper mapper;

    @Override
    public Cuenta guardar(Cuenta cuenta) {
        return mapper.toDomain(jpa.save(mapper.toEntity(cuenta)));
    }

    @Override
    public Optional<Cuenta> buscarPorId(UUID id) {
        return jpa.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Cuenta> buscarPorNumero(String numero) {
        return jpa.findByNumeroCuenta(numero).map(mapper::toDomain);
    }

    @Override
    public void eliminar(UUID id) {
        jpa.deleteById(id);
    }
}