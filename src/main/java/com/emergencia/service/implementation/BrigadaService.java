package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.Brigada;
import com.emergencia.repository.IBrigadaRepository;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IZonaRiesgoRepository;
import com.emergencia.service.IBrigadaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrigadaService extends GenericService<Brigada, Long> implements IBrigadaService {

    private final IBrigadaRepository repo;
    private final IZonaRiesgoRepository zonaRepo;

    @Override
    protected IGenericRepository<Brigada, Long> getRepo() {
        return repo;
    }

    @Override
    public Brigada save(Brigada brigada) throws Exception {
        validarZona(brigada);
        return super.save(brigada);
    }

    @Override
    public Brigada update(Long id, Brigada brigada) throws Exception {
        validarZona(brigada);
        return super.update(id, brigada);
    }

    // La zona asignada debe existir; si no, responde 404 con un mensaje claro
    private void validarZona(Brigada brigada) {
        Integer idZona = brigada.getZona() != null ? brigada.getZona().getIdZona() : null;
        if (idZona == null || !zonaRepo.existsById(idZona)) {
            throw new ModelNotFoundException("La zona de riesgo con id " + idZona + " no existe");
        }
    }

    @Override
    public List<Brigada> findByZona(Integer idZona) {
        return repo.findByZonaId(idZona);
    }

    @Override
    public List<Brigada> findByTipo(String tipo) {
        return repo.findByTipoIgnoreCase(tipo);
    }
}
