package com.emergencia.controller;

import com.emergencia.model.Alerta;
import com.emergencia.service.IAlertaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/usuario")
@RequiredArgsConstructor
public class AlertaController {
    private final IAlertaService service;

    @GetMapping
    private ResponseEntity<List<Alerta>> findAll() throws  Exception{
        List<Alerta> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<Alerta> findById(@PathVariable Integer id) throws  Exception{
        Alerta obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<Alerta> save(@RequestBody Alerta usuario) throws Exception{
        Alerta obj = service.save(usuario);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<Alerta> update(@PathVariable Integer id, @RequestBody Alerta usuario) throws Exception{
        Alerta obj = service.update(id, usuario);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
