package com.emergencia.service.implementation;

import com.emergencia.model.Alerta;
import com.emergencia.repository.IAlertaRepository;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.service.IAlertaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlertaService extends GenericService<Alerta, Integer> implements IAlertaService {
    private final IAlertaRepository repo;

    @Override
    protected IGenericRepository<Alerta, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<Alerta> findByEnabledTrue() {
        return repo.findByEnabledTrueOrderByFechaEmisionDesc();
    }

    @Override
    public List<Alerta> findByZonaRiesgo(Integer idZona) {
        return repo.findByZonaRiesgo_IdZona(idZona);
    }
}
