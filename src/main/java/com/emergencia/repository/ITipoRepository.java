package com.emergencia.repository;

import com.emergencia.model.Tipo;

import java.util.Optional;

public interface ITipoRepository extends IGenericRepository<Tipo, Integer> {
    Optional<Tipo> findByCodigo(String codigo);
}

