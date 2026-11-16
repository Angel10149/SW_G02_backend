package com.emergencia.controller;

import com.emergencia.dto.EstacionMonitoreoDTO;
import com.emergencia.model.EstacionMonitoreo;
import com.emergencia.service.IEstacionMonitoreoService;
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
@RequestMapping("/v1/estacionMonitoreo")
@RequiredArgsConstructor
@Tag(name = "Estaciones de Monitoreo", description = "Operaciones permitidas sobre la entidad EstacionMonitoreo")
public class EstacionMonitoreoController {
    private final IEstacionMonitoreoService service;

    @Qualifier("EstacionMonitoreoMapper")
    private final ModelMapper estacionMonitoreoMapper;

    @Operation(summary = "Listar estaciones de monitoreo", description = "Retorna todas las estaciones de monitoreo registradas.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<EstacionMonitoreoDTO>> findAll() throws Exception {
        List<EstacionMonitoreoDTO> list = service.findAll().stream()
                .map(estacion -> estacionMonitoreoMapper.map(estacion, EstacionMonitoreoDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @Operation(summary = "Listar estaciones de monitoreo paginadas", description = "Retorna una página de estaciones de monitoreo según los parámetros de paginación.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<EstacionMonitoreoDTO>> listPage(Pageable pageable) throws Exception {
        Page<EstacionMonitoreoDTO> page = service.listPage(pageable)
                .map(estacion -> estacionMonitoreoMapper.map(estacion, EstacionMonitoreoDTO.class));
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Obtener estación de monitoreo por ID", description = "Busca y retorna los detalles de una estación de monitoreo usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estación encontrada con éxito"),
            @ApiResponse(responseCode = "404", description = "La estación solicitada no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<EstacionMonitoreoDTO> findById(@PathVariable Integer id) throws Exception {
        EstacionMonitoreo obj = service.findById(id);
        return ResponseEntity.ok(estacionMonitoreoMapper.map(obj, EstacionMonitoreoDTO.class)); // 200
    }

    @Operation(summary = "Registrar estación de monitoreo", description = "Crea una nueva estación de monitoreo asignada a una zona de riesgo.")
    @ApiResponse(responseCode = "201", description = "Estación creada con éxito")
    @PostMapping
    public ResponseEntity<EstacionMonitoreoDTO> save(@Valid @RequestBody EstacionMonitoreoDTO dto) throws Exception {
        EstacionMonitoreo estacionMonitoreo = estacionMonitoreoMapper.map(dto, EstacionMonitoreo.class);
        estacionMonitoreo.setIdEstacionMonitoreo(null);
        EstacionMonitoreo obj = service.save(estacionMonitoreo);
        return new ResponseEntity<>(estacionMonitoreoMapper.map(obj, EstacionMonitoreoDTO.class), HttpStatus.CREATED); // 201
    }

    @Operation(summary = "Actualizar estación de monitoreo", description = "Modifica los datos de una estación de monitoreo existente.")
    @ApiResponse(responseCode = "200", description = "Estación actualizada con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<EstacionMonitoreoDTO> update(@PathVariable Integer id, @Valid @RequestBody EstacionMonitoreoDTO dto) throws Exception {
        EstacionMonitoreo estacionMonitoreo = estacionMonitoreoMapper.map(dto, EstacionMonitoreo.class);
        estacionMonitoreo.setIdEstacionMonitoreo(id);
        EstacionMonitoreo obj = service.update(id, estacionMonitoreo);
        return ResponseEntity.ok(estacionMonitoreoMapper.map(obj, EstacionMonitoreoDTO.class));
    }

    @Operation(summary = "Eliminar estación de monitoreo", description = "Elimina una estación de monitoreo por su identificador.")
    @ApiResponse(responseCode = "204", description = "Estación eliminada con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
