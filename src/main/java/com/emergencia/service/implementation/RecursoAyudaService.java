package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.RecursoAyuda;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IPuntoAyudaRepository;
import com.emergencia.repository.IRecursoAyudaRepository;
import com.emergencia.service.IRecursoAyudaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecursoAyudaService extends GenericService<RecursoAyuda, Integer> implements IRecursoAyudaService {
    private final IRecursoAyudaRepository repo;
    private final IPuntoAyudaRepository puntoRepo;

    @Override
    protected IGenericRepository<RecursoAyuda, Integer> getRepo() {
        return repo;
    }

    @Override
    public RecursoAyuda save(RecursoAyuda obj) throws Exception {
        validarRelaciones(obj);
        return super.save(obj);
    }

    @Override
    public RecursoAyuda update(Integer id, RecursoAyuda obj) throws Exception {
        validarRelaciones(obj);
        return super.update(id, obj);
    }

    // Las relaciones deben existir; si no, 404 con un mensaje claro (antes la BD respondía 409 genérico)
    private void validarRelaciones(RecursoAyuda obj) {
        Integer idPunto = obj.getPuntoAyuda() != null ? obj.getPuntoAyuda().getIdPuntoAyuda() : null;
        if (idPunto == null || !puntoRepo.existsById(idPunto)) {
            throw new ModelNotFoundException("El punto de ayuda con id " + idPunto + " no existe");
        }
    }

    @Override
    public List<RecursoAyuda> findByPuntoAyuda(Integer idPuntoAyuda) {
        return repo.findByPuntoAyuda_IdPuntoAyuda(idPuntoAyuda);
    }
}
