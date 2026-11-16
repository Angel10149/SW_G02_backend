package com.emergencia.service.implementation;

import com.emergencia.model.Brigada;
import com.emergencia.repository.IBrigadaRepository;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.service.IBrigadaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrigadaService extends GenericService<Brigada, Long> implements IBrigadaService {

    private final IBrigadaRepository repo;

    @Override
    protected IGenericRepository<Brigada, Long> getRepo() {
        return repo;
    }

    @Override
    public List<Brigada> findByZona(Integer idZona) {
        return repo.findByZonaId(idZona);
    }

    @Override
    public List<Brigada> findByTipo(String tipo) {
        return repo.findByTipoIgnoreCase(tipo);
    }
}
