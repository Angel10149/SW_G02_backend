package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.Voluntario;
import com.emergencia.repository.IBrigadaRepository;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IVoluntarioRepository;
import com.emergencia.service.IVoluntarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VoluntarioService extends GenericService<Voluntario, Long> implements IVoluntarioService {

    private final IVoluntarioRepository repo;
    private final IBrigadaRepository brigadaRepo;

    @Override
    protected IGenericRepository<Voluntario, Long> getRepo() {
        return repo;
    }

    @Override
    public Voluntario save(Voluntario voluntario) throws Exception {
        validar(voluntario, null);
        return super.save(voluntario);
    }

    @Override
    public Voluntario update(Long id, Voluntario voluntario) throws Exception {
        validar(voluntario, id);
        return super.update(id, voluntario);
    }

    // Reglas del voluntario: si tiene brigada debe existir (404) y el documento no se puede repetir (409)
    private void validar(Voluntario voluntario, Long idActual) {
        if (voluntario.getBrigada() != null && voluntario.getBrigada().getId() != null) {
            Long idBrigada = voluntario.getBrigada().getId();
            if (!brigadaRepo.existsById(idBrigada)) {
                throw new ModelNotFoundException("La brigada con id " + idBrigada + " no existe");
            }
        } else {
            voluntario.setBrigada(null);
        }
        if (voluntario.getDocumento() == null || voluntario.getDocumento().isBlank()) {
            voluntario.setDocumento(null);
        } else {
            voluntario.setDocumento(voluntario.getDocumento().trim());
            repo.findByDocumento(voluntario.getDocumento())
                    .filter(otro -> !otro.getId().equals(idActual))
                    .ifPresent(otro -> {
                        throw new ResponseStatusException(HttpStatus.CONFLICT,
                                "Ya existe un voluntario con el documento " + voluntario.getDocumento());
                    });
        }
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
