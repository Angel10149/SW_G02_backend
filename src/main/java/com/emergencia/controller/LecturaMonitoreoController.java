package com.emergencia.controller;

import com.emergencia.dto.LecturaMonitoreoDTO;
import com.emergencia.model.LecturaMonitoreo;
import com.emergencia.service.IAlertaService;
import com.emergencia.service.ILecturaMonitoreoService;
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
@RequestMapping("/v1/lecturaMonitoreo")
@RequiredArgsConstructor
@Tag(name = "Lecturas de Monitoreo", description = "Operaciones permitidas sobre la entidad LecturaMonitoreo")
public class LecturaMonitoreoController {
    private final ILecturaMonitoreoService service;
    private final IAlertaService alertaService;

    @Qualifier("LecturaMonitoreoMapper")
    private final ModelMapper lecturaMonitoreoMapper;

    @Operation(summary = "Listar lecturas de monitoreo", description = "Retorna todas las lecturas de monitoreo registradas.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<LecturaMonitoreoDTO>> findAll() throws Exception {
        List<LecturaMonitoreoDTO> list = service.findAll().stream()
                .map(lectura -> lecturaMonitoreoMapper.map(lectura, LecturaMonitoreoDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @Operation(summary = "Listar lecturas de monitoreo paginadas", description = "Retorna una página de lecturas de monitoreo según los parámetros de paginación.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<LecturaMonitoreoDTO>> listPage(Pageable pageable) throws Exception {
        Page<LecturaMonitoreoDTO> page = service.listPage(pageable)
                .map(lectura -> lecturaMonitoreoMapper.map(lectura, LecturaMonitoreoDTO.class));
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Obtener lectura de monitoreo por ID", description = "Busca y retorna los detalles de una lectura de monitoreo usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lectura encontrada con éxito"),
            @ApiResponse(responseCode = "404", description = "La lectura solicitada no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<LecturaMonitoreoDTO> findById(@PathVariable Integer id) throws Exception {
        LecturaMonitoreo obj = service.findById(id);
        return ResponseEntity.ok(lecturaMonitoreoMapper.map(obj, LecturaMonitoreoDTO.class)); // 200
    }

    @Operation(summary = "Registrar lectura de monitoreo", description = "Registra una nueva lectura de una estación de monitoreo.")
    @ApiResponse(responseCode = "201", description = "Lectura creada con éxito")
    @PostMapping
    public ResponseEntity<LecturaMonitoreoDTO> save(@Valid @RequestBody LecturaMonitoreoDTO dto) throws Exception {
        LecturaMonitoreo lecturaMonitoreo = lecturaMonitoreoMapper.map(dto, LecturaMonitoreo.class);
        lecturaMonitoreo.setIdEstacion(null);
        LecturaMonitoreo obj = service.save(lecturaMonitoreo);
        return new ResponseEntity<>(lecturaMonitoreoMapper.map(obj, LecturaMonitoreoDTO.class), HttpStatus.CREATED); // 201
    }

    @Operation(summary = "Actualizar lectura de monitoreo", description = "Modifica los datos de una lectura de monitoreo existente.")
    @ApiResponse(responseCode = "200", description = "Lectura actualizada con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<LecturaMonitoreoDTO> update(@PathVariable Integer id, @Valid @RequestBody LecturaMonitoreoDTO dto) throws Exception {
        LecturaMonitoreo lecturaMonitoreo = lecturaMonitoreoMapper.map(dto, LecturaMonitoreo.class);
        lecturaMonitoreo.setIdEstacion(id);
        LecturaMonitoreo obj = service.update(id, lecturaMonitoreo);
        return ResponseEntity.ok(lecturaMonitoreoMapper.map(obj, LecturaMonitoreoDTO.class));
    }

    @Operation(summary = "Eliminar lectura de monitoreo", description = "Elimina una lectura de monitoreo por su identificador.")
    @ApiResponse(responseCode = "204", description = "Lectura eliminada con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.findById(id); // 404 si no existe, antes de tocar las alertas
        alertaService.desvincularLectura(id);
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
