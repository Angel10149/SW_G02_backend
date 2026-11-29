package com.emergencia.controller;

import com.emergencia.dto.AlertaDTO;
import com.emergencia.model.Alerta;
import com.emergencia.model.Usuario;
import com.emergencia.service.IAlertaService;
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
@RequestMapping("/v1/alerta")
@RequiredArgsConstructor
@Tag(name = "Alertas", description = "Operaciones permitidas sobre la entidad Alerta")
public class AlertaController {
    private final IAlertaService service;
    private final AuditoriaService auditoriaService;

    @Qualifier("AlertaMapper")
    private final ModelMapper alertaMapper;

    @Operation(summary = "Listar alertas", description = "Retorna todas las alertas registradas.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<AlertaDTO>> findAll() throws Exception {
        List<AlertaDTO> list = service.findAll().stream()
                .map(alerta -> alertaMapper.map(alerta, AlertaDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @Operation(summary = "Listar alertas paginadas", description = "Retorna una página de alertas según los parámetros de paginación.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<AlertaDTO>> listPage(Pageable pageable) throws Exception {
        Page<AlertaDTO> page = service.listPage(pageable)
                .map(alerta -> alertaMapper.map(alerta, AlertaDTO.class));
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Listar alertas vigentes", description = "Retorna únicamente las alertas con estado activo/vigente.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping("/vigentes")
    public ResponseEntity<List<AlertaDTO>> findByEnabledTrue() throws Exception {
        List<AlertaDTO> list = service.findByEnabledTrue().stream()
                .map(this::toPublicDTO)
                .toList();
        return ResponseEntity.ok(list);
    }

    private AlertaDTO toPublicDTO(Alerta alerta) {
        AlertaDTO dto = alertaMapper.map(alerta, AlertaDTO.class);
        if (dto.getUsuario() != null) {
            Usuario emisorPublico = new Usuario();
            emisorPublico.setNombre(dto.getUsuario().getNombre());
            emisorPublico.setApellido(dto.getUsuario().getApellido());
            dto.setUsuario(emisorPublico);
        }
        // El reporte de origen trae datos personales del ciudadano: no se publica
        dto.setReporteOrigen(null);
        dto.setLecturaOrigen(null);
        return dto;
    }

    @Operation(summary = "Listar alertas por zona de riesgo", description = "Retorna las alertas correspondientes a una zona de riesgo específica.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping("/zona/{idZona}")
    public ResponseEntity<List<AlertaDTO>> findByZonaRiesgo(@PathVariable Integer idZona) throws Exception {
        List<AlertaDTO> list = service.findByZonaRiesgo(idZona).stream()
                .map(alerta -> alertaMapper.map(alerta, AlertaDTO.class))
                .toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Listar alertas emitidas a partir de un reporte", description = "Retorna las alertas cuyo reporte de origen es el indicado.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping("/reporte/{idReporte}")
    public ResponseEntity<List<AlertaDTO>> findByReporteOrigen(@PathVariable Integer idReporte) throws Exception {
        List<AlertaDTO> list = service.findByReporteOrigen(idReporte).stream()
                .map(alerta -> alertaMapper.map(alerta, AlertaDTO.class))
                .toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Obtener alerta por ID", description = "Busca y retorna los detalles de una alerta usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Alerta encontrada con éxito"),
            @ApiResponse(responseCode = "404", description = "La alerta solicitada no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AlertaDTO> findById(@PathVariable Integer id) throws Exception {
        Alerta obj = service.findById(id);
        return ResponseEntity.ok(alertaMapper.map(obj, AlertaDTO.class)); // 200
    }

    @Operation(summary = "Registrar alerta", description = "Crea una nueva alerta asociada a una zona y tipo de riesgo.")
    @ApiResponse(responseCode = "201", description = "Alerta creada con éxito")
    @PostMapping
    public ResponseEntity<AlertaDTO> save(@Valid @RequestBody AlertaDTO dto) throws Exception {
        Alerta alerta = alertaMapper.map(dto, Alerta.class);
        alerta.setIdAlerta(null);
        Alerta obj = service.save(alerta);
        auditoriaService.registrar("CREAR", "Alerta", "Alerta ID " + obj.getIdAlerta() + " - Nivel: " + obj.getNivel());
        return new ResponseEntity<>(alertaMapper.map(obj, AlertaDTO.class), HttpStatus.CREATED); // 201
    }

    @Operation(summary = "Actualizar alerta", description = "Modifica los datos de una alerta existente.")
    @ApiResponse(responseCode = "200", description = "Alerta actualizada con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<AlertaDTO> update(@PathVariable Integer id, @Valid @RequestBody AlertaDTO dto) throws Exception {
        Alerta alerta = alertaMapper.map(dto, Alerta.class);
        alerta.setIdAlerta(id);
        Alerta obj = service.update(id, alerta);
        auditoriaService.registrar("ACTUALIZAR", "Alerta", "Alerta ID " + obj.getIdAlerta() + " - Nivel: " + obj.getNivel());
        return ResponseEntity.ok(alertaMapper.map(obj, AlertaDTO.class));
    }

    @Operation(summary = "Eliminar alerta", description = "Elimina una alerta por su identificador.")
    @ApiResponse(responseCode = "204", description = "Alerta eliminada con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        auditoriaService.registrar("ELIMINAR", "Alerta", "Alerta ID " + id);
        return ResponseEntity.noContent().build(); // 204
    }
}
