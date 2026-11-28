package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.LecturaMonitoreo;
import com.emergencia.repository.IEstacionMonitoreoRepository;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.ILecturaMonitoreoRepository;
import com.emergencia.service.ILecturaMonitoreoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LecturaMonitoreoService extends GenericService<LecturaMonitoreo, Integer> implements ILecturaMonitoreoService {
    private  final ILecturaMonitoreoRepository repo;
    private final IEstacionMonitoreoRepository estacionRepo;
    @Override
    protected IGenericRepository<LecturaMonitoreo, Integer> getRepo() {
        return repo;
    }

    @Override
    public LecturaMonitoreo save(LecturaMonitoreo obj) throws Exception {
        validarRelaciones(obj);
        return super.save(obj);
    }

    @Override
    public LecturaMonitoreo update(Integer id, LecturaMonitoreo obj) throws Exception {
        validarRelaciones(obj);
        return super.update(id, obj);
    }

    // Las relaciones deben existir; si no, 404 con un mensaje claro (antes la BD respondía 409 genérico)
    private void validarRelaciones(LecturaMonitoreo obj) {
        Integer idEstacion = obj.getEstacionMonitoreo() != null ? obj.getEstacionMonitoreo().getIdEstacionMonitoreo() : null;
        if (idEstacion == null || !estacionRepo.existsById(idEstacion)) {
            throw new ModelNotFoundException("La estación de monitoreo con id " + idEstacion + " no existe");
        }
    }
}
