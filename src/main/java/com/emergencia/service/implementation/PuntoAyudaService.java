package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.PuntoAyuda;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IPuntoAyudaRepository;
import com.emergencia.repository.ITipoPuntoAyudaRepository;
import com.emergencia.repository.IZonaRiesgoRepository;
import com.emergencia.service.IPuntoAyudaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PuntoAyudaService extends GenericService<PuntoAyuda, Integer> implements IPuntoAyudaService {
    private  final IPuntoAyudaRepository repo;
    private final ITipoPuntoAyudaRepository tipoPuntoRepo;
    private final IZonaRiesgoRepository zonaRepo;
    @Override
    protected IGenericRepository<PuntoAyuda, Integer> getRepo() {
        return repo;
    }

    @Override
    public PuntoAyuda save(PuntoAyuda obj) throws Exception {
        validarRelaciones(obj);
        return super.save(obj);
    }

    @Override
    public PuntoAyuda update(Integer id, PuntoAyuda obj) throws Exception {
        validarRelaciones(obj);
        return super.update(id, obj);
    }

    // Las relaciones deben existir; si no, 404 con un mensaje claro (antes la BD respondía 409 genérico)
    private void validarRelaciones(PuntoAyuda obj) {
        Integer idTipo = obj.getTipoPuntoAyuda() != null ? obj.getTipoPuntoAyuda().getIdTipoPuntoAyuda() : null;
        if (idTipo == null || !tipoPuntoRepo.existsById(idTipo)) {
            throw new ModelNotFoundException("El tipo de punto de ayuda con id " + idTipo + " no existe");
        }
        Integer idZona = obj.getZonaRiesgo() != null ? obj.getZonaRiesgo().getIdZona() : null;
        if (idZona == null || !zonaRepo.existsById(idZona)) {
            throw new ModelNotFoundException("La zona de riesgo con id " + idZona + " no existe");
        }
    }
}
