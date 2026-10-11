package com.emergencia.service.implementation;

import com.emergencia.model.PuntoAyuda;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IPuntoAyudaRepository;
import com.emergencia.service.IPuntoAyudaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PuntoAyudaService extends GenericService<PuntoAyuda, Integer> implements IPuntoAyudaService {
    private  final IPuntoAyudaRepository repo;
    @Override
    protected IGenericRepository<PuntoAyuda, Integer> getRepo() {
        return repo;
    }
}
