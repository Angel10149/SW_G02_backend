package com.emergencia.controller;

import com.emergencia.model.Brigada;
import com.emergencia.service.IBrigadaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/brigada")
@RequiredArgsConstructor
public class BrigadaController {
    private final IBrigadaService service;

    @GetMapping
    private ResponseEntity<List<Brigada>> findAll() throws Exception {
        List<Brigada> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<Brigada> findById(@PathVariable Long id) throws Exception {
        Brigada obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<Brigada> save(@RequestBody Brigada brigada) throws Exception {
        Brigada obj = service.save(brigada);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<Brigada> update(@PathVariable Long id, @RequestBody Brigada brigada) throws Exception {
        Brigada obj = service.update(id, brigada);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}