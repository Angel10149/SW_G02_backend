package com.emergencia.service;

import com.emergencia.model.Brigada;

import java.util.List;

public interface IBrigadaService extends IGenericService<Brigada, Long> {

    List<Brigada> findByZona(Integer idZona);

    List<Brigada> findByTipo(String tipo);
}
