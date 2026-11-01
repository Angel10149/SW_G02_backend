package com.emergencia.controller;

import com.emergencia.dto.BrigadaDTO;
import com.emergencia.model.Brigada;
import com.emergencia.service.IBrigadaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/brigada")
@RequiredArgsConstructor
@Tag(name = "Brigadas",
        description = "Operaciones permitidas sobre la entidad Brigada")
public class BrigadaController {
    private final IBrigadaService service;

    @Qualifier("BrigadaMapper")
    private final ModelMapper modelMapper;

    @Operation(summary = "Listar brigadas", description = "Retorna todas las brigadas registradas.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    private ResponseEntity<List<BrigadaDTO>> findAll() throws Exception {
        List<BrigadaDTO> list = service.findAll().stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Obtener brigada por ID", description = "Busca y retorna los detalles de una brigada usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Brigada encontrada con éxito"),
            @ApiResponse(responseCode = "404", description = "La brigada solicitada no existe")
    })
    @GetMapping("/{id}")
    private ResponseEntity<BrigadaDTO> findById(@PathVariable Long id) throws Exception {
        Brigada obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @Operation(summary = "Registrar brigada", description = "Crea una nueva brigada asignada a una zona de riesgo.")
    @ApiResponse(responseCode = "201", description = "Brigada creada con éxito")
    @PostMapping
    private ResponseEntity<Void> save(@RequestBody BrigadaDTO dto) throws Exception {
        Brigada entity = convertToEntity(dto);
        entity.setId(null);
        Brigada obj = service.save(entity);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId())
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @Operation(summary = "Actualizar brigada", description = "Modifica los datos de una brigada existente.")
    @ApiResponse(responseCode = "200", description = "Brigada actualizada con éxito")
    @PutMapping("/{id}")
    private ResponseEntity<BrigadaDTO> update(@PathVariable Long id, @RequestBody BrigadaDTO dto) throws Exception {
        Brigada entity = convertToEntity(dto);
        entity.setId(id);
        Brigada obj = service.update(id, entity);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @Operation(summary = "Eliminar brigada", description = "Elimina una brigada por su identificador.")
    @ApiResponse(responseCode = "204", description = "Brigada eliminada con éxito")
    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private Brigada convertToEntity(BrigadaDTO dto) throws Exception {
        return modelMapper.map(dto, Brigada.class);
    }

    private BrigadaDTO convertToDTO(Brigada obj) {
        return modelMapper.map(obj, BrigadaDTO.class);
    }
}