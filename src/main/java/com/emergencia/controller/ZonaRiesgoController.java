package com.emergencia.controller;

import com.emergencia.dto.ZonaRiesgoDTO;
import com.emergencia.model.ZonaRiesgo;
import com.emergencia.service.IZonaRiesgoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/zonaRiesgo")
@RequiredArgsConstructor
public class ZonaRiesgoController {
    private final IZonaRiesgoService service;

    @Qualifier("ZonaRiesgoMapper")
    private final ModelMapper zonaRiesgoMapper;

    @GetMapping
    private ResponseEntity<List<ZonaRiesgoDTO>> findAll() throws Exception {
        List<ZonaRiesgoDTO> list = service.findAll().stream()
                .map(zonaRiesgo -> zonaRiesgoMapper.map(zonaRiesgo, ZonaRiesgoDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<ZonaRiesgoDTO> findById(@PathVariable Integer id) throws Exception {
        ZonaRiesgo obj = service.findById(id);
        return ResponseEntity.ok(zonaRiesgoMapper.map(obj, ZonaRiesgoDTO.class)); // 200
    }

    @PostMapping
    private ResponseEntity<ZonaRiesgoDTO> save(@RequestBody ZonaRiesgoDTO dto) throws Exception {
        ZonaRiesgo zonaRiesgo = zonaRiesgoMapper.map(dto, ZonaRiesgo.class);
        zonaRiesgo.setIdZona(null);
        ZonaRiesgo obj = service.save(zonaRiesgo);
        return new ResponseEntity<>(zonaRiesgoMapper.map(obj, ZonaRiesgoDTO.class), HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<ZonaRiesgoDTO> update(@PathVariable Integer id, @RequestBody ZonaRiesgoDTO dto) throws Exception {
        ZonaRiesgo zonaRiesgo = zonaRiesgoMapper.map(dto, ZonaRiesgo.class);
        zonaRiesgo.setIdZona(id);
        ZonaRiesgo obj = service.update(id, zonaRiesgo);
        return ResponseEntity.ok(zonaRiesgoMapper.map(obj, ZonaRiesgoDTO.class));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
