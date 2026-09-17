package com.emergencia.controller;

import com.emergencia.model.ZonaRiesgo;
import com.emergencia.service.IZonaRiesgoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/zonaRiesgo")
@RequiredArgsConstructor
public class ZonaRiesgoController {
    private final IZonaRiesgoService service;

    @GetMapping
    private ResponseEntity<List<ZonaRiesgo>> findAll() throws  Exception{
        List<ZonaRiesgo> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<ZonaRiesgo> findById(@PathVariable Integer id) throws  Exception{
        ZonaRiesgo obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<ZonaRiesgo> save(@RequestBody ZonaRiesgo zonaRiesgo) throws Exception{
        ZonaRiesgo obj = service.save(zonaRiesgo);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<ZonaRiesgo> update(@PathVariable Integer id, @RequestBody ZonaRiesgo zonaRiesgo) throws Exception{
        ZonaRiesgo obj = service.update(id, zonaRiesgo);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
