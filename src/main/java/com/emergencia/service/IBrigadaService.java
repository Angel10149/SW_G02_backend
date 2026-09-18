package com.emergencia.service;

import com.emergencia.model.Brigada;
import java.util.List;

public interface IBrigadaService {
    Brigada save(Brigada brigada) throws Exception;
    Brigada update(Long id, Brigada brigada) throws Exception;
    List<Brigada> findAll() throws Exception;
    Brigada findById(Long id) throws Exception;
    void delete(Long id) throws Exception;
}