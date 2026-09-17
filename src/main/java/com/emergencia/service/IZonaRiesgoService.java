package com.emergencia.service;

import java.util.List;

public interface IZonaRiesgoService {
ZonaRiesgo save(ZonaRiesgo zonaRiesgo) throws Exception;
    ZonaRiesgo update(Integer id, ZonaRiesgo zonaRiesgo) throws Exception;
    List<ZonaRiesgo> findAll() throws Exception;
    ZonaRiesgo findById(Integer id) throws Exception;
    void delete(Integer id) throws Exception;
}
