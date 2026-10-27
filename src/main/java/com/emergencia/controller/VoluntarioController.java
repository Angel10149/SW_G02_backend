package com.emergencia.controller;

import com.emergencia.dto.VoluntarioDTO;
import com.emergencia.model.Voluntario;
import com.emergencia.service.IVoluntarioService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/voluntario")
@RequiredArgsConstructor
public class VoluntarioController {
    private final IVoluntarioService service;

    @Qualifier("VoluntarioMapper")
    private final ModelMapper modelMapper;

    @GetMapping
    private ResponseEntity<List<VoluntarioDTO>> findAll() throws Exception {
        List<VoluntarioDTO> list = service.findAll().stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<VoluntarioDTO> findById(@PathVariable Long id) throws Exception {
        Voluntario obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj)); // 200
    }

    @PostMapping
    private ResponseEntity<Void> save(@RequestBody VoluntarioDTO dto) throws Exception {
        Voluntario entity = convertToEntity(dto);
        entity.setId(null);
        Voluntario obj = service.save(entity);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId())
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    private ResponseEntity<VoluntarioDTO> update(@PathVariable Long id, @RequestBody VoluntarioDTO dto) throws Exception {
        Voluntario entity = convertToEntity(dto);
        entity.setId(id);
        Voluntario obj = service.update(id, entity);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }

    private Voluntario convertToEntity(VoluntarioDTO dto) throws Exception {
        return modelMapper.map(dto, Voluntario.class);
    }

    private VoluntarioDTO convertToDTO(Voluntario obj) {
        return modelMapper.map(obj, VoluntarioDTO.class);
    }
}