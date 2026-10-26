package com.emergencia.repository;

import com.emergencia.model.Nivel;

import java.util.Optional;

public interface INivelRepository extends IGenericRepository<Nivel, Integer> {
    Optional<Nivel> findByCodigo(String codigo);
}
