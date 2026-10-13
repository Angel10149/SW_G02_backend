package com.emergencia.service.implementation;

import com.emergencia.model.ReporteIncidente;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IReporteIncidenteRepository;
import com.emergencia.service.IReporteIncidenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReporteIncidenteService extends GenericService<ReporteIncidente, Integer> implements IReporteIncidenteService {
    private final IReporteIncidenteRepository repo;

    @Override
    protected IGenericRepository<ReporteIncidente, Integer> getRepo() { return repo; }
}