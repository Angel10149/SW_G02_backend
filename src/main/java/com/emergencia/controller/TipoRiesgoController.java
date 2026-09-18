package com.emergencia.controller;

import com.emergencia.model.TipoRiesgo;
import com.emergencia.service.ITipoRiesgoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Tipos de Riesgo", description = "Catalogo de tipos de riesgo (huaico, desborde, etc.)")
@RestController
@RequestMapping("/api/tipos-riesgo")
@RequiredArgsConstructor
public class TipoRiesgoController {

    private final ITipoRiesgoService tipoRiesgoService;

    @GetMapping
    public ResponseEntity<List<TipoRiesgo>> listar() {
        return ResponseEntity.ok(tipoRiesgoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoRiesgo> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(tipoRiesgoService.obtenerPorId(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<TipoRiesgo> crear(@Valid @RequestBody TipoRiesgo tipoRiesgo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tipoRiesgoService.crear(tipoRiesgo));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<TipoRiesgo> actualizar(@PathVariable Long id, @Valid @RequestBody TipoRiesgo tipoRiesgo) {
        return ResponseEntity.ok(tipoRiesgoService.actualizar(id, tipoRiesgo));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tipoRiesgoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}