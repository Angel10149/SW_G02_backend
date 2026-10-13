package com.emergencia.controller;

import com.emergencia.model.ReporteIncidente;
import com.emergencia.service.IReporteIncidenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/reporteIncidente")
@RequiredArgsConstructor
public class ReporteIncidenteController {
    private final IReporteIncidenteService service;

    @GetMapping
    private ResponseEntity<List<ReporteIncidente>> findAll() throws Exception {
        List<ReporteIncidente> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<ReporteIncidente> findById(@PathVariable Integer id) throws Exception {
        ReporteIncidente obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<ReporteIncidente> save(@RequestBody ReporteIncidente reporteIncidente) throws Exception {
        ReporteIncidente obj = service.save(reporteIncidente);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<ReporteIncidente> update(@PathVariable Integer id, @RequestBody ReporteIncidente reporteIncidente) throws Exception {
        ReporteIncidente obj = service.update(id, reporteIncidente);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
