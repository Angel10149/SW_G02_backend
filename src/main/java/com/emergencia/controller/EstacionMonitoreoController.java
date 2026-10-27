package com.emergencia.controller;

import com.emergencia.dto.EstacionMonitoreoDTO;
import com.emergencia.model.EstacionMonitoreo;
import com.emergencia.service.IEstacionMonitoreoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/estacionMonitoreo")
@RequiredArgsConstructor
public class EstacionMonitoreoController {
    private final IEstacionMonitoreoService service;

    @Qualifier("EstacionMonitoreoMapper")
    private final ModelMapper estacionMonitoreoMapper;

    @GetMapping
    private ResponseEntity<List<EstacionMonitoreoDTO>> findAll() throws Exception {
        List<EstacionMonitoreoDTO> list = service.findAll().stream()
                .map(estacion -> estacionMonitoreoMapper.map(estacion, EstacionMonitoreoDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<EstacionMonitoreoDTO> findById(@PathVariable Integer id) throws Exception {
        EstacionMonitoreo obj = service.findById(id);
        return ResponseEntity.ok(estacionMonitoreoMapper.map(obj, EstacionMonitoreoDTO.class)); // 200
    }

    @PostMapping
    private ResponseEntity<EstacionMonitoreoDTO> save(@RequestBody EstacionMonitoreoDTO dto) throws Exception {
        EstacionMonitoreo estacionMonitoreo = estacionMonitoreoMapper.map(dto, EstacionMonitoreo.class);
        estacionMonitoreo.setIdEstacionMonitoreo(null);
        EstacionMonitoreo obj = service.save(estacionMonitoreo);
        return new ResponseEntity<>(estacionMonitoreoMapper.map(obj, EstacionMonitoreoDTO.class), HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<EstacionMonitoreoDTO> update(@PathVariable Integer id, @RequestBody EstacionMonitoreoDTO dto) throws Exception {
        EstacionMonitoreo estacionMonitoreo = estacionMonitoreoMapper.map(dto, EstacionMonitoreo.class);
        estacionMonitoreo.setIdEstacionMonitoreo(id);
        EstacionMonitoreo obj = service.update(id, estacionMonitoreo);
        return ResponseEntity.ok(estacionMonitoreoMapper.map(obj, EstacionMonitoreoDTO.class));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
