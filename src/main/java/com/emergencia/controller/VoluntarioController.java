package com.emergencia.controller;

import com.emergencia.model.Voluntario;
import com.emergencia.service.IVoluntarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/voluntario")
@RequiredArgsConstructor
public class VoluntarioController {
    private final IVoluntarioService service;

    @GetMapping
    private ResponseEntity<List<Voluntario>> findAll() throws Exception {
        List<Voluntario> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<Voluntario> findById(@PathVariable Long id) throws Exception {
        Voluntario obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<Voluntario> save(@RequestBody Voluntario voluntario) throws Exception {
        Voluntario obj = service.save(voluntario);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<Voluntario> update(@PathVariable Long id, @RequestBody Voluntario voluntario) throws Exception {
        Voluntario obj = service.update(id, voluntario);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}