package com.emergencia.controller;

import com.emergencia.dto.ReporteIncidenteDTO;
import com.emergencia.model.ReporteIncidente;
import com.emergencia.service.IReporteIncidenteService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/v1/reporteIncidente")
@RequiredArgsConstructor
public class ReporteIncidenteController {
    private final IReporteIncidenteService service;

    @Qualifier("ReporteIncidenteMapper")
    private final ModelMapper reporteIncidenteMapper;

    @GetMapping
    private ResponseEntity<List<ReporteIncidenteDTO>> findAll() throws Exception {
        List<ReporteIncidenteDTO> list = service.findAll().stream()
                .map(reporte -> reporteIncidenteMapper.map(reporte, ReporteIncidenteDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<ReporteIncidenteDTO> findById(@PathVariable Integer id) throws Exception {
        ReporteIncidente obj = service.findById(id);
        return ResponseEntity.ok(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class)); // 200
    }

    @PostMapping
    private ResponseEntity<ReporteIncidenteDTO> save(@RequestBody ReporteIncidenteDTO dto) throws Exception {
        ReporteIncidente reporteIncidente = reporteIncidenteMapper.map(dto, ReporteIncidente.class);
        reporteIncidente.setId(null); // FIX: siempre crear un registro nuevo
        // FIX: el mapper copia null si el DTO no trae fecha/estado; se restauran los valores por defecto
        if (reporteIncidente.getFecha() == null) {
            reporteIncidente.setFecha(LocalDateTime.now());
        }
        if (reporteIncidente.getEstado() == null) {
            reporteIncidente.setEstado("PENDIENTE");
        }
        ReporteIncidente obj = service.save(reporteIncidente);
        return new ResponseEntity<>(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class), HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<ReporteIncidenteDTO> update(@PathVariable Integer id, @RequestBody ReporteIncidenteDTO dto) throws Exception {
        ReporteIncidente reporteIncidente = reporteIncidenteMapper.map(dto, ReporteIncidente.class);
        reporteIncidente.setId(id); // FIX: actualizar el registro de la URL
        // FIX: si el DTO no trae fecha/estado se conservan los del registro existente
        ReporteIncidente actual = service.findById(id);
        if (actual != null) {
            if (reporteIncidente.getFecha() == null) {
                reporteIncidente.setFecha(actual.getFecha());
            }
            if (reporteIncidente.getEstado() == null) {
                reporteIncidente.setEstado(actual.getEstado());
            }
        }
        ReporteIncidente obj = service.update(id, reporteIncidente);
        return ResponseEntity.ok(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}