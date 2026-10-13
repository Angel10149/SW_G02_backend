package com.emergencia.controller;

import com.emergencia.model.TipoRiesgo;
import com.emergencia.service.ITipoRiesgoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/tipoRiesgo")
@RequiredArgsConstructor
public class TipoRiesgoController {

    private final ITipoRiesgoService service;

    @GetMapping
    private ResponseEntity<List<TipoRiesgo>> findAll() throws Exception {
        List<TipoRiesgo> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<TipoRiesgo> findById(@PathVariable Integer id) throws Exception {
        TipoRiesgo obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<TipoRiesgo> save(@RequestBody TipoRiesgo tipoRiesgo) throws Exception {
        TipoRiesgo obj = service.save(tipoRiesgo);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<TipoRiesgo> update(@PathVariable Integer id, @RequestBody TipoRiesgo tipoRiesgo) throws Exception {
        TipoRiesgo obj = service.update(id, tipoRiesgo);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}