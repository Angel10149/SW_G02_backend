package com.emergencia.service.implementation;

import com.emergencia.model.Alerta;
import com.emergencia.repository.IAlertaRepository;
import com.emergencia.service.IAlertaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstacionMonitoreoService implements IAlertaService {
    private  final IAlertaRepository repo;
    @Override
    public Alerta save(Alerta alerta) throws Exception {
        return repo.save(alerta);
    }

    @Override
    public Alerta update(Integer id, Alerta alerta) throws Exception {
        // TODO: validar el ID
        return repo.save(alerta);
    }

    @Override
    public List<Alerta> findAll() throws Exception {
        return repo.findAll();
    }

    @Override
    public Alerta findById(Integer id) throws Exception {
        return repo.findById(id).orElse(new Alerta());
    }

    @Override
    public void delete(Integer id) throws Exception {
        repo.deleteById(id);
    }
}
