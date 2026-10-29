package com.emergencia.controller;

import com.emergencia.dto.PuntoAyudaDTO;
import com.emergencia.model.PuntoAyuda;
import com.emergencia.service.IPuntoAyudaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/v1/puntoAyuda")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class PuntoAyudaController {
    private final IPuntoAyudaService service;

    @Qualifier("PuntoAyudaMapper")
    private final ModelMapper puntoAyudaMapper;

    @GetMapping
    private ResponseEntity<List<PuntoAyudaDTO>> findAll() throws Exception {
        List<PuntoAyudaDTO> list = service.findAll().stream()
                .map(punto -> puntoAyudaMapper.map(punto, PuntoAyudaDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<PuntoAyudaDTO> findById(@PathVariable Integer id) throws Exception {
        PuntoAyuda obj = service.findById(id);
        return ResponseEntity.ok(puntoAyudaMapper.map(obj, PuntoAyudaDTO.class)); // 200
    }

    @PostMapping
    private ResponseEntity<PuntoAyudaDTO> save(@RequestBody PuntoAyudaDTO dto) throws Exception {
        PuntoAyuda puntoAyuda = puntoAyudaMapper.map(dto, PuntoAyuda.class);
        puntoAyuda.setIdPuntoAyuda(null);
        PuntoAyuda obj = service.save(puntoAyuda);
        return new ResponseEntity<>(puntoAyudaMapper.map(obj, PuntoAyudaDTO.class), HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<PuntoAyudaDTO> update(@PathVariable Integer id, @RequestBody PuntoAyudaDTO dto) throws Exception {
        PuntoAyuda puntoAyuda = puntoAyudaMapper.map(dto, PuntoAyuda.class);
        puntoAyuda.setIdPuntoAyuda(id);
        PuntoAyuda obj = service.update(id, puntoAyuda);
        return ResponseEntity.ok(puntoAyudaMapper.map(obj, PuntoAyudaDTO.class));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
