package com.emergencia.service;

import com.emergencia.model.ReporteIncidente;

import java.util.List;

public interface IReporteIncidenteService extends IGenericService<ReporteIncidente, Integer> {
    List<ReporteIncidente> findByEstado(String estado);
    List<ReporteIncidente> findByZona(Integer idZona);
}
