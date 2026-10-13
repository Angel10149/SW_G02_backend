package com.emergencia.controller;

import com.emergencia.model.LecturaMonitoreo;
import com.emergencia.service.ILecturaMonitoreoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/v1/lecturaMonitoreo")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class LecturaMonitoreoController {
    private final ILecturaMonitoreoService service;

    @GetMapping
    private ResponseEntity<List<LecturaMonitoreo>> findAll() throws  Exception{
        List<LecturaMonitoreo> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<LecturaMonitoreo> findById(@PathVariable Integer id) throws  Exception{
        LecturaMonitoreo obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<LecturaMonitoreo> save(@RequestBody LecturaMonitoreo lecturaMonitoreo) throws Exception{
        LecturaMonitoreo obj = service.save(lecturaMonitoreo);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<LecturaMonitoreo> update(@PathVariable Integer id, @RequestBody LecturaMonitoreo lecturaMonitoreo) throws Exception{
        LecturaMonitoreo obj = service.update(id, lecturaMonitoreo);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
