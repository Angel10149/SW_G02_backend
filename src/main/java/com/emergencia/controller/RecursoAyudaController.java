package com.emergencia.controller;

import com.emergencia.dto.RecursoAyudaDTO;
import com.emergencia.model.RecursoAyuda;
import com.emergencia.service.IRecursoAyudaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/recursoAyuda")
@RequiredArgsConstructor
public class RecursoAyudaController {
    private final IRecursoAyudaService service;

    @Qualifier("RecursoAyudaMapper")
    private final ModelMapper recursoAyudaMapper;

    @GetMapping
    private ResponseEntity<List<RecursoAyudaDTO>> findAll() throws Exception {
        List<RecursoAyudaDTO> list = service.findAll().stream()
                .map(recurso -> recursoAyudaMapper.map(recurso, RecursoAyudaDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<RecursoAyudaDTO> findById(@PathVariable Integer id) throws Exception {
        RecursoAyuda obj = service.findById(id);
        return ResponseEntity.ok(recursoAyudaMapper.map(obj, RecursoAyudaDTO.class)); // 200
    }

    @PostMapping
    private ResponseEntity<RecursoAyudaDTO> save(@RequestBody RecursoAyudaDTO dto) throws Exception {
        RecursoAyuda recursoAyuda = recursoAyudaMapper.map(dto, RecursoAyuda.class);
        recursoAyuda.setIdRecursoAyuda(null);
        RecursoAyuda obj = service.save(recursoAyuda);
        return new ResponseEntity<>(recursoAyudaMapper.map(obj, RecursoAyudaDTO.class), HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<RecursoAyudaDTO> update(@PathVariable Integer id, @RequestBody RecursoAyudaDTO dto) throws Exception {
        RecursoAyuda recursoAyuda = recursoAyudaMapper.map(dto, RecursoAyuda.class);
        recursoAyuda.setIdRecursoAyuda(id);
        RecursoAyuda obj = service.update(id, recursoAyuda);
        return ResponseEntity.ok(recursoAyudaMapper.map(obj, RecursoAyudaDTO.class));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
