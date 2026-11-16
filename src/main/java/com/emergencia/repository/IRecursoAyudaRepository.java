package com.emergencia.repository;

import com.emergencia.model.RecursoAyuda;

import java.util.List;

public interface IRecursoAyudaRepository extends IGenericRepository<RecursoAyuda, Integer> {
    List<RecursoAyuda> findByPuntoAyuda_IdPuntoAyuda(Integer idPuntoAyuda);
}
