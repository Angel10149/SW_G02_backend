package com.emergencia.controller;

import com.emergencia.dto.VoluntarioDTO;
import com.emergencia.model.Voluntario;
import com.emergencia.service.IVoluntarioService;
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
@RequestMapping("/v1/voluntario")
@RequiredArgsConstructor
@Tag(name = "Voluntarios",
        description = "Operaciones permitidas sobre la entidad Voluntario")
public class VoluntarioController {
    private final IVoluntarioService service;

    @Qualifier("VoluntarioMapper")
    private final ModelMapper modelMapper;

    @Operation(summary = "Listar voluntarios", description = "Retorna todos los voluntarios registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    private ResponseEntity<List<VoluntarioDTO>> findAll() throws Exception {
        List<VoluntarioDTO> list = service.findAll().stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list); // 200
    }

    @Operation(summary = "Obtener voluntario por ID", description = "Busca y retorna los detalles de un voluntario usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Voluntario encontrado con éxito"),
            @ApiResponse(responseCode = "404", description = "El voluntario solicitado no existe")
    })
    @GetMapping("/{id}")
    private ResponseEntity<VoluntarioDTO> findById(@PathVariable Long id) throws Exception {
        Voluntario obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj)); // 200
    }

    @Operation(summary = "Registrar voluntario", description = "Crea un nuevo voluntario asignado a una brigada.")
    @ApiResponse(responseCode = "201", description = "Voluntario creado con éxito")
    @PostMapping
    private ResponseEntity<Void> save(@RequestBody VoluntarioDTO dto) throws Exception {
        Voluntario entity = convertToEntity(dto);
        entity.setId(null);
        Voluntario obj = service.save(entity);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId())
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @Operation(summary = "Actualizar voluntario", description = "Modifica los datos de un voluntario existente.")
    @ApiResponse(responseCode = "200", description = "Voluntario actualizado con éxito")
    @PutMapping("/{id}")
    private ResponseEntity<VoluntarioDTO> update(@PathVariable Long id, @RequestBody VoluntarioDTO dto) throws Exception {
        Voluntario entity = convertToEntity(dto);
        entity.setId(id);
        Voluntario obj = service.update(id, entity);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @Operation(summary = "Eliminar voluntario", description = "Elimina un voluntario por su identificador.")
    @ApiResponse(responseCode = "204", description = "Voluntario eliminado con éxito")
    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }

    private Voluntario convertToEntity(VoluntarioDTO dto) throws Exception {
        return modelMapper.map(dto, Voluntario.class);
    }

    private VoluntarioDTO convertToDTO(Voluntario obj) {
        return modelMapper.map(obj, VoluntarioDTO.class);
    }
}