package com.emergencia.controller;

import com.emergencia.model.RecursoAyuda;
import com.emergencia.service.IRecursoAyudaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/recursoAyuda")
@RequiredArgsConstructor
public class RecursoAyudaController {
    private final IRecursoAyudaService service;

    @GetMapping
    private ResponseEntity<List<RecursoAyuda>> findAll() throws  Exception{
        List<RecursoAyuda> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<RecursoAyuda> findById(@PathVariable Integer id) throws  Exception{
        RecursoAyuda obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<RecursoAyuda> save(@RequestBody RecursoAyuda recursoAyuda) throws Exception{
        RecursoAyuda obj = service.save(recursoAyuda);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<RecursoAyuda> update(@PathVariable Integer id, @RequestBody RecursoAyuda recursoAyuda) throws Exception{
        RecursoAyuda obj = service.update(id, recursoAyuda);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
