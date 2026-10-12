package com.emergencia.service.implementation;

import com.emergencia.model.ZonaRiesgo;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IZonaRiesgoRepository;
import com.emergencia.service.IZonaRiesgoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ZonaRiesgoService extends GenericService<ZonaRiesgo, Integer> implements IZonaRiesgoService {
    private  final IZonaRiesgoRepository repo;
    @Override
    protected IGenericRepository<ZonaRiesgo, Integer> getRepo() {
        return repo;
    }

}
