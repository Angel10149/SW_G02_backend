package com.emergencia.service;

import com.emergencia.dto.TipoRiesgoDTO;
import java.util.List;

public interface ITipoRiesgoService {
    List<TipoRiesgoDTO> listarTodos();
    TipoRiesgoDTO obtenerPorId(Long id);
    TipoRiesgoDTO crear(TipoRiesgoDTO dto);
    TipoRiesgoDTO actualizar(Long id, TipoRiesgoDTO dto);
    void eliminar(Long id);
}
