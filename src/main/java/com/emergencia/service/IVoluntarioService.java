package com.emergencia.service;

import com.emergencia.model.Voluntario;

import java.util.List;

public interface IVoluntarioService extends IGenericService<Voluntario, Long> {

    List<Voluntario> findByBrigada(Long idBrigada);

    Voluntario findByDocumento(String documento);
}
