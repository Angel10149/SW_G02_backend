package com.emergencia.controller;

import com.emergencia.dto.ReporteIncidenteDTO;
import com.emergencia.model.ReporteIncidente;
import com.emergencia.service.IReporteIncidenteService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/reporteIncidente")
@RequiredArgsConstructor
public class ReporteIncidenteController {
    private final IReporteIncidenteService service;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    @GetMapping
    private ResponseEntity<List<ReporteIncidenteDTO>> findAll() throws Exception {
        List<ReporteIncidenteDTO> list = service.findAll().stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    private ResponseEntity<ReporteIncidenteDTO> findById(@PathVariable Integer id) throws Exception {
        ReporteIncidente obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @PostMapping
    private ResponseEntity<Void> save(@RequestBody ReporteIncidenteDTO dto) throws Exception {
        ReporteIncidente obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId())
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    private ResponseEntity<ReporteIncidenteDTO> update(@PathVariable Integer id, @RequestBody ReporteIncidenteDTO dto) throws Exception {
        ReporteIncidente obj = service.update(id, convertToEntity(dto));
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private ReporteIncidente convertToEntity(ReporteIncidenteDTO dto) throws Exception {
        return modelMapper.map(dto, ReporteIncidente.class);
    }

    private ReporteIncidenteDTO convertToDTO(ReporteIncidente obj) {
        return modelMapper.map(obj, ReporteIncidenteDTO.class);
    }
}