package com.emergencia.service.implementation;

import com.emergencia.model.ZonaRiesgo;
import com.emergencia.repository.IZonaRiesgoRepository;
import com.emergencia.service.IZonaRiesgoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ZonaRiesgoService implements IZonaRiesgoService {
    private  final IZonaRiesgoRepository repo;
    @Override
    public ZonaRiesgo save(ZonaRiesgo zonaRiesgo) throws Exception {
        return repo.save(zonaRiesgo);
    }

    @Override
    public ZonaRiesgo update(Integer id, ZonaRiesgo zonaRiesgo) throws Exception {
        // TODO: validar el ID
        return repo.save(zonaRiesgo);
    }

    @Override
    public List<ZonaRiesgo> findAll() throws Exception {
        return repo.findAll();
    }

    @Override
    public ZonaRiesgo findById(Integer id) throws Exception {
        return repo.findById(id).orElse(new ZonaRiesgo());
    }

    @Override
    public void delete(Integer id) throws Exception {
        repo.deleteById(id);
    }
}
