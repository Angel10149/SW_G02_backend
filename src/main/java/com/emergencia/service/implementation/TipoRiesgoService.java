package com.emergencia.service.implementation;

import com.emergencia.model.TipoRiesgo;
import com.emergencia.repository.ITipoRiesgoRepository;
import com.emergencia.service.ITipoRiesgoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TipoRiesgoService implements ITipoRiesgoService {

    private final ITipoRiesgoRepository repo;

    @Override
    public TipoRiesgo save(TipoRiesgo tipoRiesgo) throws Exception {
        return repo.save(tipoRiesgo);
    }

    @Override
    public TipoRiesgo update(Long id, TipoRiesgo tipoRiesgo) throws Exception {
        // TODO: validar el ID
        return repo.save(tipoRiesgo);
    }

    @Override
    public List<TipoRiesgo> findAll() throws Exception {
        return repo.findAll();
    }

    @Override
    public TipoRiesgo findById(Long id) throws Exception {
        return repo.findById(id).orElse(new TipoRiesgo());
    }

    @Override
    public void delete(Long id) throws Exception {
        repo.deleteById(id);
    }
}