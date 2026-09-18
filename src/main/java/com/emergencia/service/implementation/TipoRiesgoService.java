package com.emergencia.service.implementation;

import com.emergencia.exception.ResourceNotFoundException;
import com.emergencia.model.TipoRiesgo;
import com.emergencia.repository.ITipoRiesgoRepository;
import com.emergencia.service.ITipoRiesgoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TipoRiesgoService implements ITipoRiesgoService {

    private final ITipoRiesgoRepository tipoRiesgoRepository;

    @Override
    public List<TipoRiesgo> listarTodos() {
        return tipoRiesgoRepository.findAll();
    }

    @Override
    public TipoRiesgo obtenerPorId(Long id) {
        return buscarPorIdOrThrow(id);
    }

    @Override
    @Transactional
    public TipoRiesgo crear(TipoRiesgo tipoRiesgo) {
        return tipoRiesgoRepository.save(tipoRiesgo);
    }

    @Override
    @Transactional
    public TipoRiesgo actualizar(Long id, TipoRiesgo tipoRiesgo) {
        TipoRiesgo t = buscarPorIdOrThrow(id);
        t.setNombre(tipoRiesgo.getNombre());
        t.setDescripcion(tipoRiesgo.getDescripcion());
        return tipoRiesgoRepository.save(t);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        tipoRiesgoRepository.delete(buscarPorIdOrThrow(id));
    }

    private TipoRiesgo buscarPorIdOrThrow(Long id) {
        return tipoRiesgoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tipo de riesgo no encontrado con id: " + id));
    }
}