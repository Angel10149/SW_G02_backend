package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.EstacionMonitoreo;
import com.emergencia.repository.IEstacionMonitoreoRepository;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.ITipoRepository;
import com.emergencia.repository.IZonaRiesgoRepository;
import com.emergencia.service.IEstacionMonitoreoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EstacionMonitoreoService extends GenericService<EstacionMonitoreo, Integer> implements IEstacionMonitoreoService {
    private  final IEstacionMonitoreoRepository repo;
    private final ITipoRepository tipoRepo;
    private final IZonaRiesgoRepository zonaRepo;
    @Override
    protected IGenericRepository<EstacionMonitoreo, Integer> getRepo() {
        return repo;
    }

    @Override
    public EstacionMonitoreo save(EstacionMonitoreo obj) throws Exception {
        validarRelaciones(obj);
        return super.save(obj);
    }

    @Override
    public EstacionMonitoreo update(Integer id, EstacionMonitoreo obj) throws Exception {
        validarRelaciones(obj);
        return super.update(id, obj);
    }

    // Las relaciones deben existir; si no, 404 con un mensaje claro (antes la BD respondía 409 genérico)
    private void validarRelaciones(EstacionMonitoreo obj) {
        Integer idTipo = obj.getTipo() != null ? obj.getTipo().getIdTipo() : null;
        if (idTipo == null || !tipoRepo.existsById(idTipo)) {
            throw new ModelNotFoundException("El tipo de estación con id " + idTipo + " no existe");
        }
        Integer idZona = obj.getZonaRiesgo() != null ? obj.getZonaRiesgo().getIdZona() : null;
        if (idZona == null || !zonaRepo.existsById(idZona)) {
            throw new ModelNotFoundException("La zona de riesgo con id " + idZona + " no existe");
        }
    }

}
