package com.emergencia.controller;

import com.emergencia.model.TipoRiesgo;
import com.emergencia.service.ITipoRiesgoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Tipos de Riesgo", description = "Catalogo de tipos de riesgo (huaico, desborde, etc.)")
@RestController
@RequestMapping("/api/tipos-riesgo")
@RequiredArgsConstructor
public class TipoRiesgoController {

    private final ITipoRiesgoService tipoRiesgoService;

    @GetMapping
    public ResponseEntity<List<TipoRiesgo>> listar() throws Exception {
        return ResponseEntity.ok(tipoRiesgoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoRiesgo> obtener(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(tipoRiesgoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<TipoRiesgo> crear(@RequestBody TipoRiesgo tipoRiesgo) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(tipoRiesgoService.save(tipoRiesgo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoRiesgo> actualizar(@PathVariable Long id, @RequestBody TipoRiesgo tipoRiesgo) throws Exception {
        return ResponseEntity.ok(tipoRiesgoService.update(id, tipoRiesgo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) throws Exception {
        tipoRiesgoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}