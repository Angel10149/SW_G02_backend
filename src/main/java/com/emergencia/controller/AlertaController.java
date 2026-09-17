package com.emergencia.controller;

<<<<<<< HEAD
import com.emergencia.model.Alerta;
import com.emergencia.service.IAlertaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
=======
import com.emergencia.dto.AlertaDTO;
import com.emergencia.service.AlertaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
>>>>>>> main
import org.springframework.web.bind.annotation.*;

import java.util.List;

<<<<<<< HEAD
@RestController
@RequestMapping("/v1/alerta")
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
    private ResponseEntity<Alerta> save(@RequestBody Alerta alerta) throws Exception{
        Alerta obj = service.save(alerta);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<Alerta> update(@PathVariable Integer id, @RequestBody Alerta alerta) throws Exception{
        Alerta obj = service.update(id, alerta);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
=======
@Tag(name = "Alertas", description = "Alertas tempranas emitidas por zona y tipo de riesgo")
@RestController
@RequestMapping("/api/alertas")
@RequiredArgsConstructor
public class AlertaController {

    private final AlertaService alertaService;

    @GetMapping
    public ResponseEntity<List<AlertaDTO>> listar() {
        return ResponseEntity.ok(alertaService.listarTodas());
    }

    // Endpoint pensado para el ciudadano: solo alertas vigentes
    @GetMapping("/activas")
    public ResponseEntity<List<AlertaDTO>> listarActivas() {
        return ResponseEntity.ok(alertaService.listarActivas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlertaDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(alertaService.obtenerPorId(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERADOR')")
    @PostMapping
    public ResponseEntity<AlertaDTO> crear(@Valid @RequestBody AlertaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alertaService.crear(dto));
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERADOR')")
    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<AlertaDTO> finalizar(@PathVariable Long id) {
        return ResponseEntity.ok(alertaService.finalizar(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        alertaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
>>>>>>> main
