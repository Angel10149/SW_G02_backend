package com.emergencia.repository;

import com.emergencia.model.ReporteIncidente;

import java.util.List;

public interface IReporteIncidenteRepository extends IGenericRepository<ReporteIncidente, Integer> {
    List<ReporteIncidente> findByEstadoOrderByFechaDesc(String estado);
    List<ReporteIncidente> findByZona_IdZona(Integer idZona);
}
