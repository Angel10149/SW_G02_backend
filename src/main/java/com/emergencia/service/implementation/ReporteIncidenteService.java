package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.ReporteIncidente;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IReporteIncidenteRepository;
import com.emergencia.repository.IZonaRiesgoRepository;
import com.emergencia.service.IReporteIncidenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReporteIncidenteService extends GenericService<ReporteIncidente, Integer> implements IReporteIncidenteService {
    private final IReporteIncidenteRepository repo;
    private final IZonaRiesgoRepository zonaRepo;

    @Override
    protected IGenericRepository<ReporteIncidente, Integer> getRepo() {
        return repo;
    }

    @Override
    public ReporteIncidente save(ReporteIncidente obj) throws Exception {
        validarRelaciones(obj);
        return super.save(obj);
    }

    @Override
    public ReporteIncidente update(Integer id, ReporteIncidente obj) throws Exception {
        validarRelaciones(obj);
        return super.update(id, obj);
    }

    // Las relaciones deben existir; si no, 404 con un mensaje claro (antes la BD respondía 409 genérico)
    private void validarRelaciones(ReporteIncidente obj) {
        Integer idZona = obj.getZona() != null ? obj.getZona().getIdZona() : null;
        if (idZona == null || !zonaRepo.existsById(idZona)) {
            throw new ModelNotFoundException("La zona de riesgo con id " + idZona + " no existe");
        }
    }

    @Override
    public List<ReporteIncidente> findByEstado(String estado) {
        return repo.findByEstadoOrderByFechaDesc(estado);
    }

    @Override
    public List<ReporteIncidente> findByZona(Integer idZona) {
        return repo.findByZona_IdZona(idZona);
    }
}
