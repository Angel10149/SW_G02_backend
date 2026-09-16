package com.emergencia.service;

import com.emergencia.dto.AlertaDTO;
import java.util.List;

public interface AlertaService {
    List<AlertaDTO> listarTodas();
    List<AlertaDTO> listarActivas();
    AlertaDTO obtenerPorId(Long id);
    AlertaDTO crear(AlertaDTO dto);
    AlertaDTO finalizar(Long id);
    void eliminar(Long id);
}