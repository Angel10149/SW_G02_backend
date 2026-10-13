package com.emergencia.service.implementation;

import com.emergencia.model.TipoRiesgo;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.ITipoRiesgoRepository;
import com.emergencia.service.ITipoRiesgoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TipoRiesgoService extends GenericService<TipoRiesgo, Integer> implements ITipoRiesgoService {

    private final ITipoRiesgoRepository repo;

    @Override
    protected IGenericRepository<TipoRiesgo, Integer> getRepo() { return repo; }
}