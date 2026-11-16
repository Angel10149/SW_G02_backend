package com.emergencia.service.implementation;

import com.emergencia.model.Voluntario;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IVoluntarioRepository;
import com.emergencia.service.IVoluntarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VoluntarioService extends GenericService<Voluntario, Long> implements IVoluntarioService {

    private final IVoluntarioRepository repo;

    @Override
    protected IGenericRepository<Voluntario, Long> getRepo() {
        return repo;
    }

    @Override
    public List<Voluntario> findByBrigada(Long idBrigada) {
        return repo.findByBrigadaId(idBrigada);
    }

    @Override
    public Voluntario findByDocumento(String documento) {
        return repo.findByDocumento(documento).orElse(null);
    }
}
