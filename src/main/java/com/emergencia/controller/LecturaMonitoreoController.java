package com.emergencia.controller;

import com.emergencia.dto.LecturaMonitoreoDTO;
import com.emergencia.model.LecturaMonitoreo;
import com.emergencia.service.ILecturaMonitoreoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/v1/lecturaMonitoreo")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class LecturaMonitoreoController {
    private final ILecturaMonitoreoService service;

    @Qualifier("LecturaMonitoreoMapper")
    private final ModelMapper lecturaMonitoreoMapper;

    @GetMapping
    private ResponseEntity<List<LecturaMonitoreoDTO>> findAll() throws Exception {
        List<LecturaMonitoreoDTO> list = service.findAll().stream()
                .map(lectura -> lecturaMonitoreoMapper.map(lectura, LecturaMonitoreoDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<LecturaMonitoreoDTO> findById(@PathVariable Integer id) throws Exception {
        LecturaMonitoreo obj = service.findById(id);
        return ResponseEntity.ok(lecturaMonitoreoMapper.map(obj, LecturaMonitoreoDTO.class)); // 200
    }

    @PostMapping
    private ResponseEntity<LecturaMonitoreoDTO> save(@RequestBody LecturaMonitoreoDTO dto) throws Exception {
        LecturaMonitoreo lecturaMonitoreo = lecturaMonitoreoMapper.map(dto, LecturaMonitoreo.class);
        lecturaMonitoreo.setIdEstacion(null);
        LecturaMonitoreo obj = service.save(lecturaMonitoreo);
        return new ResponseEntity<>(lecturaMonitoreoMapper.map(obj, LecturaMonitoreoDTO.class), HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<LecturaMonitoreoDTO> update(@PathVariable Integer id, @RequestBody LecturaMonitoreoDTO dto) throws Exception {
        LecturaMonitoreo lecturaMonitoreo = lecturaMonitoreoMapper.map(dto, LecturaMonitoreo.class);
        lecturaMonitoreo.setIdEstacion(id);
        LecturaMonitoreo obj = service.update(id, lecturaMonitoreo);
        return ResponseEntity.ok(lecturaMonitoreoMapper.map(obj, LecturaMonitoreoDTO.class));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
