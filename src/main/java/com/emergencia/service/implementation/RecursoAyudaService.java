package com.emergencia.service.implementation;

import com.emergencia.model.RecursoAyuda;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IRecursoAyudaRepository;
import com.emergencia.service.IRecursoAyudaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RecursoAyudaService extends GenericService<RecursoAyuda, Integer> implements IRecursoAyudaService {
    private  final IRecursoAyudaRepository repo;
    @Override
    protected IGenericRepository<RecursoAyuda, Integer> getRepo() {
        return repo;
    }
}
