package com.emergencia.service;

import com.emergencia.model.Alerta;

import java.util.List;

public interface IAlertaService extends IGenericService<Alerta, Integer> {
    List<Alerta> findByEnabledTrue();
    List<Alerta> findByZonaRiesgo(Integer idZona);
}
