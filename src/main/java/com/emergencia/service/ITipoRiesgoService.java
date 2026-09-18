package com.emergencia.service;

import com.emergencia.model.TipoRiesgo;
import java.util.List;

public interface ITipoRiesgoService {
    List<TipoRiesgo> listarTodos();
    TipoRiesgo obtenerPorId(Long id);
    TipoRiesgo crear(TipoRiesgo tipoRiesgo);
    TipoRiesgo actualizar(Long id, TipoRiesgo tipoRiesgo);
    void eliminar(Long id);
}