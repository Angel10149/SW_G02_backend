package com.emergencia.controller;

import com.emergencia.model.EstacionMonitoreo;
import com.emergencia.service.IEstacionMonitoreoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/estacionMonitoreo")
@RequiredArgsConstructor
public class EstacionMonitoreoController {
    private final IEstacionMonitoreoService service;

    @GetMapping
    private ResponseEntity<List<EstacionMonitoreo>> findAll() throws  Exception{
        List<EstacionMonitoreo> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<EstacionMonitoreo> findById(@PathVariable Integer id) throws  Exception{
        EstacionMonitoreo obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<EstacionMonitoreo> save(@RequestBody EstacionMonitoreo estacionMonitoreo) throws Exception{
        EstacionMonitoreo obj = service.save(estacionMonitoreo);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<EstacionMonitoreo> update(@PathVariable Integer id, @RequestBody EstacionMonitoreo estacionMonitoreo) throws Exception{
        EstacionMonitoreo obj = service.update(id, estacionMonitoreo);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
