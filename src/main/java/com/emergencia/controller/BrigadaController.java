package com.emergencia.controller;

import com.emergencia.dto.BrigadaDTO;
import com.emergencia.model.Brigada;
import com.emergencia.service.IBrigadaService;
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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/brigada")
@RequiredArgsConstructor
@Tag(name = "Brigadas", description = "Operaciones permitidas sobre la entidad Brigada")
public class BrigadaController {

    private final IBrigadaService service;

    @Qualifier("BrigadaMapper")
    private final ModelMapper modelMapper;

    @Operation(summary = "Listar brigadas", description = "Retorna todas las brigadas registradas.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<BrigadaDTO>> findAll() throws Exception {
        List<BrigadaDTO> list = service.findAll().stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Listar brigadas con paginación", description = "Retorna una página de brigadas.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<BrigadaDTO>> listPage(Pageable pageable) throws Exception {
        Page<BrigadaDTO> page = service.listPage(pageable).map(this::convertToDTO);
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Obtener brigada por ID", description = "Busca y retorna los detalles de una brigada usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Brigada encontrada con éxito"),
            @ApiResponse(responseCode = "404", description = "La brigada solicitada no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<BrigadaDTO> findById(@PathVariable Long id) throws Exception {
        Brigada obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @Operation(summary = "Listar brigadas por zona de riesgo", description = "Retorna las brigadas asignadas a una zona de riesgo específica.")
    @ApiResponse(responseCode = "200", description = "Brigadas obtenidas con éxito")
    @GetMapping("/zona/{idZona}")
    public ResponseEntity<List<BrigadaDTO>> findByZona(@PathVariable Integer idZona) throws Exception {
        List<BrigadaDTO> list = service.findByZona(idZona).stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Listar brigadas por tipo", description = "Retorna las brigadas filtradas por su especialidad o tipo (ej. RESCATE, PRIMEROS_AUXILIOS).")
    @ApiResponse(responseCode = "200", description = "Brigadas obtenidas con éxito")
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<BrigadaDTO>> findByTipo(@PathVariable String tipo) throws Exception {
        List<BrigadaDTO> list = service.findByTipo(tipo).stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Registrar brigada", description = "Crea una nueva brigada asignada a una zona de riesgo.")
    @ApiResponse(responseCode = "201", description = "Brigada creada con éxito")
    @PostMapping
    public ResponseEntity<BrigadaDTO> save(@Valid @RequestBody BrigadaDTO dto) throws Exception {
        Brigada entity = convertToEntity(dto);
        entity.setId(null);
        Brigada obj = service.save(entity);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId())
                .toUri();
        return ResponseEntity.created(location).body(convertToDTO(obj));
    }

    @Operation(summary = "Actualizar brigada", description = "Modifica los datos de una brigada existente.")
    @ApiResponse(responseCode = "200", description = "Brigada actualizada con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<BrigadaDTO> update(@PathVariable Long id, @Valid @RequestBody BrigadaDTO dto) throws Exception {
        Brigada entity = convertToEntity(dto);
        entity.setId(id);
        Brigada obj = service.update(id, entity);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @Operation(summary = "Eliminar brigada", description = "Elimina una brigada por su identificador.")
    @ApiResponse(responseCode = "204", description = "Brigada eliminada con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private Brigada convertToEntity(BrigadaDTO dto) {
        return modelMapper.map(dto, Brigada.class);
    }

    private BrigadaDTO convertToDTO(Brigada obj) {
        return modelMapper.map(obj, BrigadaDTO.class);
    }
}
