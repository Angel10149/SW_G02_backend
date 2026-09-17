package com.emergencia.service.impl;

import com.emergencia.dto.AlertaDTO;
import com.emergencia.exception.ResourceNotFoundException;
import com.emergencia.model.*;
import com.emergencia.repository.AlertaRepository;
import com.emergencia.repository.TipoRiesgoRepository;
import com.emergencia.repository.ZonaRiesgoRepository;
import com.emergencia.service.AlertaService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AlertaServiceImpl implements AlertaService {

    private final AlertaRepository alertaRepository;
    private final ZonaRiesgoRepository zonaRiesgoRepository;
    private final TipoRiesgoRepository tipoRiesgoRepository;

    @Override
    public List<AlertaDTO> listarTodas() {
        return alertaRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<AlertaDTO> listarActivas() {
        return alertaRepository.findByEstado(EstadoAlerta.ACTIVA).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public AlertaDTO obtenerPorId(Long id) {
        return toDTO(buscarPorIdOrThrow(id));
    }

    @Override
    @Transactional
    public AlertaDTO crear(AlertaDTO dto) {
        ZonaRiesgo zona = zonaRiesgoRepository.findById(dto.getZonaId())
                .orElseThrow(() -> new ResourceNotFoundException("Zona no encontrada con id: " + dto.getZonaId()));
        TipoRiesgo tipoRiesgo = tipoRiesgoRepository.findById(dto.getTipoRiesgoId())
                .orElseThrow(() -> new ResourceNotFoundException("Tipo de riesgo no encontrado con id: " + dto.getTipoRiesgoId()));

        Usuario emisor = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Alerta a = new Alerta();
        a.setZona(zona);
        a.setTipoRiesgo(tipoRiesgo);
        a.setEmisor(emisor);
        a.setNivel(dto.getNivel());
        a.setDescripcion(dto.getDescripcion());
        a.setFechaEmision(LocalDateTime.now());
        a.setEstado(EstadoAlerta.ACTIVA);

        return toDTO(alertaRepository.save(a));
    }

    @Override
    @Transactional
    public AlertaDTO finalizar(Long id) {
        Alerta a = buscarPorIdOrThrow(id);
        a.setEstado(EstadoAlerta.FINALIZADA);
        return toDTO(alertaRepository.save(a));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        alertaRepository.delete(buscarPorIdOrThrow(id));
    }
    AlertaController
    private Alerta buscarPorIdOrThrow(Long id) {
        return alertaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Alerta no encontrada con id: " + id));
    }

    private AlertaDTO toDTO(Alerta a) {
        return new AlertaDTO(
                a.getId(), a.getZona().getId(), a.getZona().getNombre(),
                a.getTipoRiesgo().getId(), a.getTipoRiesgo().getNombre(),
                a.getEmisor().getId(), a.getEmisor().getNombre() + " " + a.getEmisor().getApellido(),
                a.getNivel(), a.getDescripcion(), a.getFechaEmision(), a.getEstado()
        );
    }
}