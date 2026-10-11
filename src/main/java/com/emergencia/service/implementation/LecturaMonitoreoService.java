package com.emergencia.service.implementation;

import com.emergencia.model.LecturaMonitoreo;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.ILecturaMonitoreoRepository;
import com.emergencia.service.ILecturaMonitoreoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LecturaMonitoreoService extends GenericService<LecturaMonitoreo, Integer> implements ILecturaMonitoreoService {
    private  final ILecturaMonitoreoRepository repo;
    @Override
    protected IGenericRepository<LecturaMonitoreo, Integer> getRepo() {
        return repo;
    }
}
