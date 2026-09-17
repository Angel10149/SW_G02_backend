package com.emergencia.service;

import com.emergencia.model.Alerta;

import java.util.List;

public interface IAlertaService {
Alerta save(Alerta alerta) throws Exception;
    Alerta update(Integer id, Alerta alerta) throws Exception;
    List<Alerta> findAll() throws Exception;
    Alerta findById(Integer id) throws Exception;
    void delete(Integer id) throws Exception;
}
