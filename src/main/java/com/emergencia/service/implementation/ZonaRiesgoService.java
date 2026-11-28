package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.ZonaRiesgo;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.INivelRiesgoRepository;
import com.emergencia.repository.IZonaRiesgoRepository;
import com.emergencia.service.IZonaRiesgoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ZonaRiesgoService extends GenericService<ZonaRiesgo, Integer> implements IZonaRiesgoService {
    private  final IZonaRiesgoRepository repo;
    private final INivelRiesgoRepository nivelRiesgoRepo;
    @Override
    protected IGenericRepository<ZonaRiesgo, Integer> getRepo() {
        return repo;
    }

    @Override
    public ZonaRiesgo save(ZonaRiesgo obj) throws Exception {
        validarRelaciones(obj);
        return super.save(obj);
    }

    @Override
    public ZonaRiesgo update(Integer id, ZonaRiesgo obj) throws Exception {
        validarRelaciones(obj);
        return super.update(id, obj);
    }

    // Las relaciones deben existir; si no, 404 con un mensaje claro (antes la BD respondía 409 genérico)
    private void validarRelaciones(ZonaRiesgo obj) {
        Integer idNivel = obj.getNivelRiesgo() != null ? obj.getNivelRiesgo().getIdNivelRiesgo() : null;
        if (idNivel == null || !nivelRiesgoRepo.existsById(idNivel)) {
            throw new ModelNotFoundException("El nivel de riesgo con id " + idNivel + " no existe");
        }
    }

}
