package com.emergencia.controller;

import com.emergencia.dto.ReporteIncidenteDTO;
import com.emergencia.model.ReporteIncidente;
import com.emergencia.service.IReporteIncidenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    public ResponseEntity<List<ReporteIncidenteDTO>> findAll() throws Exception {
        List<ReporteIncidenteDTO> list = service.findAll().stream()
                .map(reporte -> reporteIncidenteMapper.map(reporte, ReporteIncidenteDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/pageable")
    public ResponseEntity<Page<ReporteIncidenteDTO>> listPage(Pageable pageable) throws Exception {
        Page<ReporteIncidenteDTO> page = service.listPage(pageable)
                .map(reporte -> reporteIncidenteMapper.map(reporte, ReporteIncidenteDTO.class));
        return ResponseEntity.ok(page);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ReporteIncidenteDTO>> findByEstado(@PathVariable String estado) throws Exception {
        List<ReporteIncidenteDTO> list = service.findByEstado(estado).stream()
                .map(reporte -> reporteIncidenteMapper.map(reporte, ReporteIncidenteDTO.class))
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/zona/{idZona}")
    public ResponseEntity<List<ReporteIncidenteDTO>> findByZona(@PathVariable Integer idZona) throws Exception {
        List<ReporteIncidenteDTO> list = service.findByZona(idZona).stream()
                .map(reporte -> reporteIncidenteMapper.map(reporte, ReporteIncidenteDTO.class))
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReporteIncidenteDTO> findById(@PathVariable Integer id) throws Exception {
        ReporteIncidente obj = service.findById(id);
        return ResponseEntity.ok(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class)); // 200
    }

    @PostMapping
    public ResponseEntity<ReporteIncidenteDTO> save(@Valid @RequestBody ReporteIncidenteDTO dto) throws Exception {
        ReporteIncidente reporteIncidente = reporteIncidenteMapper.map(dto, ReporteIncidente.class);
        reporteIncidente.setId(null);
        if (reporteIncidente.getFecha() == null) {
            reporteIncidente.setFecha(LocalDateTime.now());
        }
        if (reporteIncidente.getEstado() == null || reporteIncidente.getEstado().isBlank()) {
            reporteIncidente.setEstado("PENDIENTE");
        }
        ReporteIncidente obj = service.save(reporteIncidente);
        return new ResponseEntity<>(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class), HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReporteIncidenteDTO> update(@PathVariable Integer id, @Valid @RequestBody ReporteIncidenteDTO dto) throws Exception {
        ReporteIncidente reporteIncidente = reporteIncidenteMapper.map(dto, ReporteIncidente.class);
        reporteIncidente.setId(id);
        ReporteIncidente actual = service.findById(id);
        if (actual != null) {
            if (reporteIncidente.getFecha() == null) {
                reporteIncidente.setFecha(actual.getFecha());
            }
            if (reporteIncidente.getEstado() == null || reporteIncidente.getEstado().isBlank()) {
                reporteIncidente.setEstado(actual.getEstado());
            }
        }
        ReporteIncidente obj = service.update(id, reporteIncidente);
        return ResponseEntity.ok(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
