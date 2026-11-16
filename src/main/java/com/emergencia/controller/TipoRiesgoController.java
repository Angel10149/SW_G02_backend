package com.emergencia.controller;

import com.emergencia.dto.TipoRiesgoDTO;
import com.emergencia.model.TipoRiesgo;
import com.emergencia.service.ITipoRiesgoService;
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
@RequestMapping("/v1/tipoRiesgo")
@RequiredArgsConstructor
@Tag(name = "Tipos de Riesgo", description = "Operaciones permitidas sobre la entidad TipoRiesgo")
public class TipoRiesgoController {

    private final ITipoRiesgoService service;

    @Qualifier("TipoRiesgoMapper")
    private final ModelMapper tipoRiesgoMapper;

    @Operation(summary = "Listar tipos de riesgo", description = "Retorna todos los tipos de riesgo registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<TipoRiesgoDTO>> findAll() throws Exception {
        List<TipoRiesgoDTO> list = service.findAll().stream()
                .map(tipoRiesgo -> tipoRiesgoMapper.map(tipoRiesgo, TipoRiesgoDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @Operation(summary = "Listar tipos de riesgo con paginación", description = "Retorna una página de tipos de riesgo.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<TipoRiesgoDTO>> listPage(Pageable pageable) throws Exception {
        Page<TipoRiesgoDTO> page = service.listPage(pageable)
                .map(tipoRiesgo -> tipoRiesgoMapper.map(tipoRiesgo, TipoRiesgoDTO.class));
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Obtener tipo de riesgo por ID", description = "Busca y retorna los detalles de un tipo de riesgo usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tipo de riesgo encontrado con éxito"),
            @ApiResponse(responseCode = "404", description = "El tipo de riesgo solicitado no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TipoRiesgoDTO> findById(@PathVariable Integer id) throws Exception {
        TipoRiesgo obj = service.findById(id);
        return ResponseEntity.ok(tipoRiesgoMapper.map(obj, TipoRiesgoDTO.class)); // 200
    }

    @Operation(summary = "Registrar tipo de riesgo", description = "Crea un nuevo tipo de riesgo en el catálogo.")
    @ApiResponse(responseCode = "201", description = "Tipo de riesgo creado con éxito")
    @PostMapping
    public ResponseEntity<TipoRiesgoDTO> save(@Valid @RequestBody TipoRiesgoDTO dto) throws Exception {
        TipoRiesgo tipoRiesgo = tipoRiesgoMapper.map(dto, TipoRiesgo.class);
        tipoRiesgo.setId(null);
        TipoRiesgo obj = service.save(tipoRiesgo);
        return new ResponseEntity<>(tipoRiesgoMapper.map(obj, TipoRiesgoDTO.class), HttpStatus.CREATED); // 201
    }

    @Operation(summary = "Actualizar tipo de riesgo", description = "Modifica los datos de un tipo de riesgo existente.")
    @ApiResponse(responseCode = "200", description = "Tipo de riesgo actualizado con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<TipoRiesgoDTO> update(@PathVariable Integer id, @Valid @RequestBody TipoRiesgoDTO dto) throws Exception {
        TipoRiesgo tipoRiesgo = tipoRiesgoMapper.map(dto, TipoRiesgo.class);
        tipoRiesgo.setId(id);
        TipoRiesgo obj = service.update(id, tipoRiesgo);
        return ResponseEntity.ok(tipoRiesgoMapper.map(obj, TipoRiesgoDTO.class));
    }

    @Operation(summary = "Eliminar tipo de riesgo", description = "Elimina un tipo de riesgo por su identificador.")
    @ApiResponse(responseCode = "204", description = "Tipo de riesgo eliminado con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
