package com.emergencia.controller;

import com.emergencia.model.Brigada;
import com.emergencia.service.IBrigadaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Brigadas", description = "Equipos de respuesta y voluntariado")
@RestController
@RequestMapping("/api/brigadas")
@RequiredArgsConstructor
public class BrigadaController {

    private final IBrigadaService brigadaService;

    @GetMapping
    public ResponseEntity<List<Brigada>> listar() throws Exception {
        return ResponseEntity.ok(brigadaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Brigada> obtener(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(brigadaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Brigada> crear(@RequestBody Brigada brigada) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(brigadaService.save(brigada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Brigada> actualizar(@PathVariable Long id, @RequestBody Brigada brigada) throws Exception {
        return ResponseEntity.ok(brigadaService.update(id, brigada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) throws Exception {
        brigadaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}