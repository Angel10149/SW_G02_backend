package com.emergencia.service;

import com.emergencia.model.Voluntario;

import java.util.List;

public interface IVoluntarioService extends IGenericService<Voluntario, Long> {

    List<Voluntario> findByBrigada(Long idBrigada);

    Voluntario findByDocumento(String documento);

    Voluntario postular(Voluntario voluntario) throws Exception;

    Voluntario aprobar(Long id, Long idBrigada, String observacion) throws Exception;

    Voluntario rechazar(Long id, String observacion) throws Exception;
}
