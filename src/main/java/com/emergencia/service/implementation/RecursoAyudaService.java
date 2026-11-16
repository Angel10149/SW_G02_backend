package com.emergencia.service.implementation;

import com.emergencia.model.RecursoAyuda;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IRecursoAyudaRepository;
import com.emergencia.service.IRecursoAyudaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecursoAyudaService extends GenericService<RecursoAyuda, Integer> implements IRecursoAyudaService {
    private final IRecursoAyudaRepository repo;

    @Override
    protected IGenericRepository<RecursoAyuda, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<RecursoAyuda> findByPuntoAyuda(Integer idPuntoAyuda) {
        return repo.findByPuntoAyuda_IdPuntoAyuda(idPuntoAyuda);
    }
}
