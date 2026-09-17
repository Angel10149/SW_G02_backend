//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.emergencia.controller;

import com.emergencia.dto.EstacionMonitoreoDTO;
import com.emergencia.service.EstacionMonitoreoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.Generated;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(
        name = "Estaciones de Monitoreo",
        description = "Estaciones de sensores (pluviometro, nivel de rio, etc.)"
)
@RestController
@RequestMapping({"/api/estaciones"})
public class EstacionMonitoreoController {
    private final EstacionMonitoreoService estacionService;

    @GetMapping
    public ResponseEntity<List<EstacionMonitoreoDTO>> listar() {
        return ResponseEntity.ok(this.estacionService.listarTodas());
    }

    @GetMapping({"/{id}"})
    public ResponseEntity<EstacionMonitoreoDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(this.estacionService.obtenerPorId(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<EstacionMonitoreoDTO> crear(@RequestBody @Valid EstacionMonitoreoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.estacionService.crear(dto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping({"/{id}"})
    public ResponseEntity<EstacionMonitoreoDTO> actualizar(@PathVariable Long id, @RequestBody @Valid EstacionMonitoreoDTO dto) {
        return ResponseEntity.ok(this.estacionService.actualizar(id, dto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping({"/{id}"})
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        this.estacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Generated
    public EstacionMonitoreoController(final EstacionMonitoreoService estacionService) {
        this.estacionService = estacionService;
    }
}
