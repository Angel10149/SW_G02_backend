package com.emergencia.controller;

import com.emergencia.dto.TipoRiesgoDTO;
import com.emergencia.model.TipoRiesgo;
import com.emergencia.service.ITipoRiesgoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/tipoRiesgo")
@RequiredArgsConstructor
public class TipoRiesgoController {
    private final ITipoRiesgoService service;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    @GetMapping
    private ResponseEntity<List<TipoRiesgoDTO>> findAll() throws Exception {
        List<TipoRiesgoDTO> list = service.findAll().stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    private ResponseEntity<TipoRiesgoDTO> findById(@PathVariable Integer id) throws Exception {
        TipoRiesgo obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @PostMapping
    private ResponseEntity<Void> save(@RequestBody TipoRiesgoDTO dto) throws Exception {
        TipoRiesgo obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId())
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    private ResponseEntity<TipoRiesgoDTO> update(@PathVariable Integer id, @RequestBody TipoRiesgoDTO dto) throws Exception {
        TipoRiesgo obj = service.update(id, convertToEntity(dto));
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private TipoRiesgo convertToEntity(TipoRiesgoDTO dto) throws Exception {
        return modelMapper.map(dto, TipoRiesgo.class);
    }

    private TipoRiesgoDTO convertToDTO(TipoRiesgo obj) {
        return modelMapper.map(obj, TipoRiesgoDTO.class);
    }
}