package com.emergencia.controller;

import com.emergencia.dto.ReporteIncidenteDTO;
import com.emergencia.model.ReporteIncidente;
import com.emergencia.service.IReporteIncidenteService;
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
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/v1/reporteIncidente")
@RequiredArgsConstructor
@Tag(name = "Reportes de Incidente", description = "Operaciones permitidas sobre la entidad ReporteIncidente")
public class ReporteIncidenteController {
    private final IReporteIncidenteService service;
    private final AuditoriaService auditoriaService;

    @Qualifier("ReporteIncidenteMapper")
    private final ModelMapper reporteIncidenteMapper;

    @Operation(summary = "Listar reportes de incidente", description = "Retorna todos los reportes de incidentes registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<ReporteIncidenteDTO>> findAll() throws Exception {
        List<ReporteIncidenteDTO> list = service.findAll().stream()
                .map(reporte -> reporteIncidenteMapper.map(reporte, ReporteIncidenteDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @Operation(summary = "Listar reportes de incidente con paginación", description = "Retorna una página de reportes de incidentes.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<ReporteIncidenteDTO>> listPage(Pageable pageable) throws Exception {
        Page<ReporteIncidenteDTO> page = service.listPage(pageable)
                .map(reporte -> reporteIncidenteMapper.map(reporte, ReporteIncidenteDTO.class));
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Listar reportes de incidente por estado", description = "Retorna los reportes de incidente filtrados por su estado (PENDIENTE, EN_PROCESO, ATENDIDO, etc.).")
    @ApiResponse(responseCode = "200", description = "Reportes por estado obtenidos con éxito")
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ReporteIncidenteDTO>> findByEstado(@PathVariable String estado) throws Exception {
        List<ReporteIncidenteDTO> list = service.findByEstado(estado).stream()
                .map(reporte -> reporteIncidenteMapper.map(reporte, ReporteIncidenteDTO.class))
                .toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Listar reportes de incidente por zona de riesgo", description = "Retorna los reportes de incidente vinculados a una zona de riesgo específica.")
    @ApiResponse(responseCode = "200", description = "Reportes por zona obtenidos con éxito")
    @GetMapping("/zona/{idZona}")
    public ResponseEntity<List<ReporteIncidenteDTO>> findByZona(@PathVariable Integer idZona) throws Exception {
        List<ReporteIncidenteDTO> list = service.findByZona(idZona).stream()
                .map(reporte -> reporteIncidenteMapper.map(reporte, ReporteIncidenteDTO.class))
                .toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Obtener reporte de incidente por ID", description = "Busca y retorna los detalles de un reporte de incidente usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reporte encontrado con éxito"),
            @ApiResponse(responseCode = "404", description = "El reporte solicitado no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ReporteIncidenteDTO> findById(@PathVariable Integer id) throws Exception {
        ReporteIncidente obj = service.findById(id);
        return ResponseEntity.ok(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class)); // 200
    }

    @Operation(summary = "Registrar reporte de incidente", description = "Permite registrar un nuevo reporte ciudadano de incidente.")
    @ApiResponse(responseCode = "201", description = "Reporte creado con éxito")
    @PostMapping
    public ResponseEntity<ReporteIncidenteDTO> save(@Valid @RequestBody ReporteIncidenteDTO dto) throws Exception {
        ReporteIncidente reporteIncidente = reporteIncidenteMapper.map(dto, ReporteIncidente.class);
        reporteIncidente.setId(null);
        // La fecha siempre es la del servidor; un ciudadano sin sesión no puede elegir el estado
        reporteIncidente.setFecha(LocalDateTime.now());
        if (esAnonimo() || reporteIncidente.getEstado() == null || reporteIncidente.getEstado().isBlank()) {
            reporteIncidente.setEstado("PENDIENTE");
        }
        ReporteIncidente obj = service.save(reporteIncidente);
        auditoriaService.registrar("CREAR", "ReporteIncidente", "Reporte ID " + obj.getId() + " - Estado: " + obj.getEstado());
        return new ResponseEntity<>(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class), HttpStatus.CREATED); // 201
    }

    @Operation(summary = "Actualizar reporte de incidente", description = "Modifica los datos o el estado de un reporte de incidente existente.")
    @ApiResponse(responseCode = "200", description = "Reporte actualizado con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<ReporteIncidenteDTO> update(@PathVariable Integer id, @Valid @RequestBody ReporteIncidenteDTO dto) throws Exception {
        ReporteIncidente reporteIncidente = reporteIncidenteMapper.map(dto, ReporteIncidente.class);
        reporteIncidente.setId(id);
        ReporteIncidente actual = service.findById(id);
        if (actual != null) {
            // La fecha del reporte no cambia al editarlo
            reporteIncidente.setFecha(actual.getFecha());
            if (reporteIncidente.getEstado() == null || reporteIncidente.getEstado().isBlank()) {
                reporteIncidente.setEstado(actual.getEstado());
            }
        }
        ReporteIncidente obj = service.update(id, reporteIncidente);
        auditoriaService.registrar("ACTUALIZAR", "ReporteIncidente", "Reporte ID " + obj.getId() + " - Estado: " + obj.getEstado());
        return ResponseEntity.ok(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class));
    }

    // true si la petición llega sin token (portal del ciudadano)
    private boolean esAnonimo() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken;
    }

    @Operation(summary = "Eliminar reporte de incidente", description = "Elimina un reporte de incidente por su identificador.")
    @ApiResponse(responseCode = "204", description = "Reporte eliminado con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        auditoriaService.registrar("ELIMINAR", "ReporteIncidente", "Reporte ID " + id);
        return ResponseEntity.noContent().build(); // 204
    }
}
