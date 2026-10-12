package com.emergencia.service.implementation;

import com.emergencia.model.EstacionMonitoreo;
import com.emergencia.repository.IEstacionMonitoreoRepository;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.service.IEstacionMonitoreoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EstacionMonitoreoService extends GenericService<EstacionMonitoreo, Integer> implements IEstacionMonitoreoService {
    private  final IEstacionMonitoreoRepository repo;
    @Override
    protected IGenericRepository<EstacionMonitoreo, Integer> getRepo() {
        return repo;
    }

}
