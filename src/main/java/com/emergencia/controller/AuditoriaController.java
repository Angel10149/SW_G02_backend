package com.emergencia.controller;

import com.emergencia.model.Auditoria;
import com.emergencia.service.implementation.AuditoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/auditoria")
@RequiredArgsConstructor
@Tag(name = "Auditoría", description = "Consulta de registros de auditoría del sistema (solo Administrador)")
public class AuditoriaController {

    private final AuditoriaService service;

    @Operation(summary = "Listar registros de auditoría", description = "Retorna todos los eventos de auditoría ordenados del más reciente al más antiguo.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<Auditoria>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(summary = "Listar auditoría paginada", description = "Retorna una página de registros de auditoría.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<Auditoria>> listPage(Pageable pageable) {
        return ResponseEntity.ok(service.listPage(pageable));
    }

    @Operation(summary = "Listar auditoría por entidad", description = "Retorna los registros de auditoría filtrados por nombre de entidad.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping("/entidad/{entidad}")
    public ResponseEntity<List<Auditoria>> findByEntidad(@PathVariable String entidad) {
        return ResponseEntity.ok(service.findByEntidad(entidad));
    }
}
