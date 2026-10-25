package com.emergencia.repository;

import com.emergencia.model.TipoPuntoAyuda;

import java.util.Optional;

public interface ITipoPuntoAyudaRepository extends IGenericRepository<TipoPuntoAyuda, Integer> {
    Optional<TipoPuntoAyuda> findByCodigo(String codigo);
}
