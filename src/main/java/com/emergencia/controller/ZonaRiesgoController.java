package com.emergencia.controller;

import com.emergencia.dto.ZonaRiesgoDTO;
import com.emergencia.model.ZonaRiesgo;
import com.emergencia.service.IZonaRiesgoService;
import com.emergencia.service.implementation.AuditoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/zonaRiesgo")
@RequiredArgsConstructor
@Tag(name = "Zonas de Riesgo", description = "Operaciones permitidas sobre la entidad ZonaRiesgo")
public class ZonaRiesgoController {
    private final IZonaRiesgoService service;
    private final AuditoriaService auditoriaService;

    @Qualifier("ZonaRiesgoMapper")
    private final ModelMapper zonaRiesgoMapper;

    @Operation(summary = "Listar zonas de riesgo", description = "Retorna todas las zonas de riesgo registradas.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<ZonaRiesgoDTO>> findAll() throws Exception {
        List<ZonaRiesgoDTO> list = service.findAll().stream()
                .map(zonaRiesgo -> zonaRiesgoMapper.map(zonaRiesgo, ZonaRiesgoDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @Operation(summary = "Listar zonas de riesgo paginadas", description = "Retorna una página de zonas de riesgo según los parámetros de paginación.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<ZonaRiesgoDTO>> listPage(Pageable pageable) throws Exception {
        Page<ZonaRiesgoDTO> page = service.listPage(pageable)
                .map(zonaRiesgo -> zonaRiesgoMapper.map(zonaRiesgo, ZonaRiesgoDTO.class));
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Obtener zona de riesgo por ID", description = "Busca y retorna los detalles de una zona de riesgo usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Zona de riesgo encontrada con éxito"),
            @ApiResponse(responseCode = "404", description = "La zona de riesgo solicitada no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ZonaRiesgoDTO> findById(@PathVariable Integer id) throws Exception {
        ZonaRiesgo obj = service.findById(id);
        return ResponseEntity.ok(zonaRiesgoMapper.map(obj, ZonaRiesgoDTO.class)); // 200
    }

    @Operation(summary = "Registrar zona de riesgo", description = "Crea una nueva zona de riesgo con su nivel de riesgo y ubicación.")
    @ApiResponse(responseCode = "201", description = "Zona de riesgo creada con éxito")
    @PostMapping
    public ResponseEntity<ZonaRiesgoDTO> save(@Valid @RequestBody ZonaRiesgoDTO dto) throws Exception {
        ZonaRiesgo zonaRiesgo = zonaRiesgoMapper.map(dto, ZonaRiesgo.class);
        zonaRiesgo.setIdZona(null);
        ZonaRiesgo obj = service.save(zonaRiesgo);
        auditoriaService.registrar("CREAR", "ZonaRiesgo", "Zona ID " + obj.getIdZona() + " - Nombre: " + obj.getNombre());
        return new ResponseEntity<>(zonaRiesgoMapper.map(obj, ZonaRiesgoDTO.class), HttpStatus.CREATED); // 201
    }

    @Operation(summary = "Actualizar zona de riesgo", description = "Modifica los datos de una zona de riesgo existente.")
    @ApiResponse(responseCode = "200", description = "Zona de riesgo actualizada con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<ZonaRiesgoDTO> update(@PathVariable Integer id, @Valid @RequestBody ZonaRiesgoDTO dto) throws Exception {
        ZonaRiesgo zonaRiesgo = zonaRiesgoMapper.map(dto, ZonaRiesgo.class);
        zonaRiesgo.setIdZona(id);
        ZonaRiesgo obj = service.update(id, zonaRiesgo);
        auditoriaService.registrar("ACTUALIZAR", "ZonaRiesgo", "Zona ID " + obj.getIdZona() + " - Nombre: " + obj.getNombre());
        return ResponseEntity.ok(zonaRiesgoMapper.map(obj, ZonaRiesgoDTO.class));
    }

    @Operation(summary = "Eliminar zona de riesgo", description = "Elimina una zona de riesgo por su identificador.")
    @ApiResponse(responseCode = "204", description = "Zona de riesgo eliminada con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        auditoriaService.registrar("ELIMINAR", "ZonaRiesgo", "Zona ID " + id);
        return ResponseEntity.noContent().build(); // 204
    }
}
