package com.emergencia.controller;

import com.emergencia.dto.BrigadaDTO;
import com.emergencia.model.Brigada;
import com.emergencia.service.IBrigadaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/brigada")
@RequiredArgsConstructor
public class BrigadaController {
    private final IBrigadaService service;

    @Qualifier("BrigadaMapper")
    private final ModelMapper modelMapper;

    @GetMapping
    private ResponseEntity<List<BrigadaDTO>> findAll() throws Exception {
        List<BrigadaDTO> list = service.findAll().stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    private ResponseEntity<BrigadaDTO> findById(@PathVariable Long id) throws Exception {
        Brigada obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @PostMapping
    private ResponseEntity<Void> save(@RequestBody BrigadaDTO dto) throws Exception {
        Brigada entity = convertToEntity(dto);
        entity.setId(null);
        Brigada obj = service.save(entity);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId())
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    private ResponseEntity<BrigadaDTO> update(@PathVariable Long id, @RequestBody BrigadaDTO dto) throws Exception {
        Brigada entity = convertToEntity(dto);
        entity.setId(id);
        Brigada obj = service.update(id, entity);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private Brigada convertToEntity(BrigadaDTO dto) throws Exception {
        return modelMapper.map(dto, Brigada.class);
    }

    private BrigadaDTO convertToDTO(Brigada obj) {
        return modelMapper.map(obj, BrigadaDTO.class);
    }
}