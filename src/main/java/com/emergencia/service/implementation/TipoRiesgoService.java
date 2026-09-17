package com.emergencia.service.implementation;

import com.emergencia.dto.TipoRiesgoDTO;
import com.emergencia.exception.ResourceNotFoundException;
import com.emergencia.model.TipoRiesgo;
import com.emergencia.repository.ITipoRiesgoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TipoRiesgoService implements TipoRiesgoService {

    private final ITipoRiesgoRepository tipoRiesgoRepository;

    @Override
    public List<TipoRiesgoDTO> listarTodos() {
        return tipoRiesgoRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public TipoRiesgoDTO obtenerPorId(Long id) {
        return toDTO(buscarPorIdOrThrow(id));
    }

    @Override
    @Transactional
    public TipoRiesgoDTO crear(TipoRiesgoDTO dto) {
        TipoRiesgo t = new TipoRiesgo();
        t.setNombre(dto.getNombre());
        t.setDescripcion(dto.getDescripcion());
        return toDTO(tipoRiesgoRepository.save(t));
    }

    @Override
    @Transactional
    public TipoRiesgoDTO actualizar(Long id, TipoRiesgoDTO dto) {
        TipoRiesgo t = buscarPorIdOrThrow(id);
        t.setNombre(dto.getNombre());
        t.setDescripcion(dto.getDescripcion());
        return toDTO(tipoRiesgoRepository.save(t));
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

    private TipoRiesgoDTO toDTO(TipoRiesgo t) {
        return new TipoRiesgoDTO(t.getId(), t.getNombre(), t.getDescripcion());
    }
}
