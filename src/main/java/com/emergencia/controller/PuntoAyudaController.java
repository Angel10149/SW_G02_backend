package com.emergencia.controller;

import com.emergencia.dto.PuntoAyudaDTO;
import com.emergencia.model.PuntoAyuda;
import com.emergencia.service.IPuntoAyudaService;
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
@RequestMapping("/v1/puntoAyuda")
@RequiredArgsConstructor
@Tag(name = "Puntos de Ayuda", description = "Operaciones permitidas sobre la entidad PuntoAyuda")
public class PuntoAyudaController {
    private final IPuntoAyudaService service;

    @Qualifier("PuntoAyudaMapper")
    private final ModelMapper puntoAyudaMapper;

    @Operation(summary = "Listar puntos de ayuda", description = "Retorna todos los puntos de ayuda registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<PuntoAyudaDTO>> findAll() throws Exception {
        List<PuntoAyudaDTO> list = service.findAll().stream()
                .map(punto -> puntoAyudaMapper.map(punto, PuntoAyudaDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @Operation(summary = "Listar puntos de ayuda paginados", description = "Retorna una página de puntos de ayuda según los parámetros de paginación.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<PuntoAyudaDTO>> listPage(Pageable pageable) throws Exception {
        Page<PuntoAyudaDTO> page = service.listPage(pageable)
                .map(punto -> puntoAyudaMapper.map(punto, PuntoAyudaDTO.class));
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Obtener punto de ayuda por ID", description = "Busca y retorna los detalles de un punto de ayuda usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Punto de ayuda encontrado con éxito"),
            @ApiResponse(responseCode = "404", description = "El punto de ayuda solicitado no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<PuntoAyudaDTO> findById(@PathVariable Integer id) throws Exception {
        PuntoAyuda obj = service.findById(id);
        return ResponseEntity.ok(puntoAyudaMapper.map(obj, PuntoAyudaDTO.class)); // 200
    }

    @Operation(summary = "Registrar punto de ayuda", description = "Crea un nuevo punto de ayuda asociado a una zona de riesgo.")
    @ApiResponse(responseCode = "201", description = "Punto de ayuda creado con éxito")
    @PostMapping
    public ResponseEntity<PuntoAyudaDTO> save(@Valid @RequestBody PuntoAyudaDTO dto) throws Exception {
        PuntoAyuda puntoAyuda = puntoAyudaMapper.map(dto, PuntoAyuda.class);
        puntoAyuda.setIdPuntoAyuda(null);
        PuntoAyuda obj = service.save(puntoAyuda);
        return new ResponseEntity<>(puntoAyudaMapper.map(obj, PuntoAyudaDTO.class), HttpStatus.CREATED); // 201
    }

    @Operation(summary = "Actualizar punto de ayuda", description = "Modifica los datos de un punto de ayuda existente.")
    @ApiResponse(responseCode = "200", description = "Punto de ayuda actualizado con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<PuntoAyudaDTO> update(@PathVariable Integer id, @Valid @RequestBody PuntoAyudaDTO dto) throws Exception {
        PuntoAyuda puntoAyuda = puntoAyudaMapper.map(dto, PuntoAyuda.class);
        puntoAyuda.setIdPuntoAyuda(id);
        PuntoAyuda obj = service.update(id, puntoAyuda);
        return ResponseEntity.ok(puntoAyudaMapper.map(obj, PuntoAyudaDTO.class));
    }

    @Operation(summary = "Eliminar punto de ayuda", description = "Elimina un punto de ayuda por su identificador.")
    @ApiResponse(responseCode = "204", description = "Punto de ayuda eliminado con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
