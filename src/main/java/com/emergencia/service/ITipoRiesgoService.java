package com.emergencia.service;

import com.emergencia.model.TipoRiesgo;
import java.util.List;

public interface ITipoRiesgoService {
    TipoRiesgo save(TipoRiesgo tipoRiesgo) throws Exception;
    TipoRiesgo update(Long id, TipoRiesgo tipoRiesgo) throws Exception;
    List<TipoRiesgo> findAll() throws Exception;
    TipoRiesgo findById(Long id) throws Exception;
    void delete(Long id) throws Exception;
}