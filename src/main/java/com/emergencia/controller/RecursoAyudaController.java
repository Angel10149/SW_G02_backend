package com.emergencia.controller;

import com.emergencia.dto.RecursoAyudaDTO;
import com.emergencia.model.RecursoAyuda;
import com.emergencia.service.IRecursoAyudaService;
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
@RequestMapping("/v1/recursoAyuda")
@RequiredArgsConstructor
@Tag(name = "Recursos de Ayuda", description = "Operaciones permitidas sobre la entidad RecursoAyuda")
public class RecursoAyudaController {
    private final IRecursoAyudaService service;

    @Qualifier("RecursoAyudaMapper")
    private final ModelMapper recursoAyudaMapper;

    @Operation(summary = "Listar recursos de ayuda", description = "Retorna todos los recursos de ayuda registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<RecursoAyudaDTO>> findAll() throws Exception {
        List<RecursoAyudaDTO> list = service.findAll().stream()
                .map(recurso -> recursoAyudaMapper.map(recurso, RecursoAyudaDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @Operation(summary = "Listar recursos de ayuda paginados", description = "Retorna una página de recursos de ayuda según los parámetros de paginación.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<RecursoAyudaDTO>> listPage(Pageable pageable) throws Exception {
        Page<RecursoAyudaDTO> page = service.listPage(pageable)
                .map(recurso -> recursoAyudaMapper.map(recurso, RecursoAyudaDTO.class));
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Listar recursos por punto de ayuda", description = "Retorna los recursos disponibles asignados a un punto de ayuda o albergue.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping("/puntoAyuda/{idPuntoAyuda}")
    public ResponseEntity<List<RecursoAyudaDTO>> findByPuntoAyuda(@PathVariable Integer idPuntoAyuda) throws Exception {
        List<RecursoAyudaDTO> list = service.findByPuntoAyuda(idPuntoAyuda).stream()
                .map(recurso -> recursoAyudaMapper.map(recurso, RecursoAyudaDTO.class))
                .toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Obtener recurso de ayuda por ID", description = "Busca y retorna los detalles de un recurso de ayuda usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Recurso de ayuda encontrado con éxito"),
            @ApiResponse(responseCode = "404", description = "El recurso de ayuda solicitado no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<RecursoAyudaDTO> findById(@PathVariable Integer id) throws Exception {
        RecursoAyuda obj = service.findById(id);
        return ResponseEntity.ok(recursoAyudaMapper.map(obj, RecursoAyudaDTO.class)); // 200
    }

    @Operation(summary = "Registrar recurso de ayuda", description = "Crea un nuevo recurso asignado a un punto de ayuda.")
    @ApiResponse(responseCode = "201", description = "Recurso de ayuda creado con éxito")
    @PostMapping
    public ResponseEntity<RecursoAyudaDTO> save(@Valid @RequestBody RecursoAyudaDTO dto) throws Exception {
        RecursoAyuda recursoAyuda = recursoAyudaMapper.map(dto, RecursoAyuda.class);
        recursoAyuda.setIdRecursoAyuda(null);
        RecursoAyuda obj = service.save(recursoAyuda);
        return new ResponseEntity<>(recursoAyudaMapper.map(obj, RecursoAyudaDTO.class), HttpStatus.CREATED); // 201
    }

    @Operation(summary = "Actualizar recurso de ayuda", description = "Modifica los datos de un recurso de ayuda existente.")
    @ApiResponse(responseCode = "200", description = "Recurso de ayuda actualizado con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<RecursoAyudaDTO> update(@PathVariable Integer id, @Valid @RequestBody RecursoAyudaDTO dto) throws Exception {
        RecursoAyuda recursoAyuda = recursoAyudaMapper.map(dto, RecursoAyuda.class);
        recursoAyuda.setIdRecursoAyuda(id);
        RecursoAyuda obj = service.update(id, recursoAyuda);
        return ResponseEntity.ok(recursoAyudaMapper.map(obj, RecursoAyudaDTO.class));
    }

    @Operation(summary = "Eliminar recurso de ayuda", description = "Elimina un recurso de ayuda por su identificador.")
    @ApiResponse(responseCode = "204", description = "Recurso de ayuda eliminado con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
