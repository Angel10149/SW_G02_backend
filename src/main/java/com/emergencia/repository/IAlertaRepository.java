package com.emergencia.repository;

import com.emergencia.model.Alerta;

import java.util.List;

public interface IAlertaRepository extends IGenericRepository<Alerta, Integer> {
    List<Alerta> findByEnabledTrueOrderByFechaEmisionDesc();
    List<Alerta> findByZonaRiesgo_IdZona(Integer idZona);
    List<Alerta> findByReporteOrigen_IdOrderByFechaEmisionDesc(Integer idReporte);
    List<Alerta> findByLecturaOrigen_IdEstacion(Integer idLectura);
}
