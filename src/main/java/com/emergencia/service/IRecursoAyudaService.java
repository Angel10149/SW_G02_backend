package com.emergencia.service;

import com.emergencia.model.RecursoAyuda;

import java.util.List;

public interface IRecursoAyudaService extends IGenericService<RecursoAyuda, Integer> {
    List<RecursoAyuda> findByPuntoAyuda(Integer idPuntoAyuda);
}
