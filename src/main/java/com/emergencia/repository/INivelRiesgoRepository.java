package com.emergencia.repository;

import com.emergencia.model.NivelRiesgo;

import java.util.Optional;

public interface INivelRiesgoRepository extends IGenericRepository<NivelRiesgo, Integer> {
    Optional<NivelRiesgo> findByCodigo(String codigo);
}

