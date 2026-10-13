package com.emergencia.controller;

import com.emergencia.model.PuntoAyuda;
import com.emergencia.service.IPuntoAyudaService;
import lombok.RequiredArgsConstructor;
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

    @GetMapping
    private ResponseEntity<List<PuntoAyuda>> findAll() throws  Exception{
        List<PuntoAyuda> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<PuntoAyuda> findById(@PathVariable Integer id) throws  Exception{
        PuntoAyuda obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<PuntoAyuda> save(@RequestBody PuntoAyuda puntoAyuda) throws Exception{
        PuntoAyuda obj = service.save(puntoAyuda);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<PuntoAyuda> update(@PathVariable Integer id, @RequestBody PuntoAyuda puntoAyuda) throws Exception{
        PuntoAyuda obj = service.update(id, puntoAyuda);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
