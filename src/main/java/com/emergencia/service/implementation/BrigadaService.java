package com.emergencia.service.implementation;

import com.emergencia.model.Brigada;
import com.emergencia.repository.IBrigadaRepository;
import com.emergencia.service.IBrigadaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrigadaService implements IBrigadaService {

    private final IBrigadaRepository repo;

    @Override
    public Brigada save(Brigada brigada) throws Exception {
        return repo.save(brigada);
    }

    @Override
    public Brigada update(Long id, Brigada brigada) throws Exception {
        // TODO: validar el ID
        return repo.save(brigada);
    }

    @Override
    public List<Brigada> findAll() throws Exception {
        return repo.findAll();
    }

    @Override
    public Brigada findById(Long id) throws Exception {
        return repo.findById(id).orElse(new Brigada());
    }

    @Override
    public void delete(Long id) throws Exception {
        repo.deleteById(id);
    }
}