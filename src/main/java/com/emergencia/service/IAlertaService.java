package com.emergencia.service;

import com.emergencia.model.Alerta;

import java.util.List;

public interface IAlertaService extends IGenericService<Alerta, Integer> {
    List<Alerta> findByEnabledTrue();
    List<Alerta> findByZonaRiesgo(Integer idZona);
    List<Alerta> findByReporteOrigen(Integer idReporte);
    void desvincularReporte(Integer idReporte);
    void desvincularLectura(Integer idLectura);
}
