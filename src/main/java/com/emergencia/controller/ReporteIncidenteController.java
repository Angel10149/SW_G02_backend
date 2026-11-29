package com.emergencia.controller;

import com.emergencia.dto.CambioEstadoReporteDTO;
import com.emergencia.dto.ReporteIncidenteDTO;
import com.emergencia.dto.SeguimientoReporteDTO;
import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.Brigada;
import com.emergencia.model.HistorialReporte;
import com.emergencia.model.PuntoAyuda;
import com.emergencia.model.ReporteIncidente;
import com.emergencia.repository.IBrigadaRepository;
import com.emergencia.repository.IPuntoAyudaRepository;
import com.emergencia.service.IAlertaService;
import com.emergencia.service.IReporteIncidenteService;
import com.emergencia.service.implementation.AuditoriaService;
import com.emergencia.service.implementation.HistorialReporteService;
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
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/v1/reporteIncidente")
@RequiredArgsConstructor
@Tag(name = "Reportes de Incidente", description = "Operaciones permitidas sobre la entidad ReporteIncidente")
public class ReporteIncidenteController {
    private final IReporteIncidenteService service;
    private final AuditoriaService auditoriaService;
    private final HistorialReporteService historialService;
    private final IAlertaService alertaService;
    private final IBrigadaRepository brigadaRepo;
    private final IPuntoAyudaRepository puntoAyudaRepo;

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
        reporteIncidente.setBrigada(null);
        reporteIncidente.setPuntoAyuda(null);
        // La fecha siempre es la del servidor; un ciudadano sin sesión no puede elegir el estado
        reporteIncidente.setFecha(LocalDateTime.now());
        if (esAnonimo() || reporteIncidente.getEstado() == null || reporteIncidente.getEstado().isBlank()) {
            reporteIncidente.setEstado("PENDIENTE");
        }
        ReporteIncidente obj = service.save(reporteIncidente);
        historialService.registrar(obj, esAnonimo()
                ? "Reporte recibido desde el portal ciudadano"
                : "Reporte registrado por el operador");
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
        String estadoAnterior = actual.getEstado();
        if (actual != null) {
            // La fecha, la brigada y el albergue no cambian al editarlo (tienen sus propios pasos)
            reporteIncidente.setFecha(actual.getFecha());
            reporteIncidente.setBrigada(actual.getBrigada());
            reporteIncidente.setPuntoAyuda(actual.getPuntoAyuda());
            if (reporteIncidente.getEstado() == null || reporteIncidente.getEstado().isBlank()) {
                reporteIncidente.setEstado(actual.getEstado());
            }
        }
        ReporteIncidente obj = service.update(id, reporteIncidente);
        if (!obj.getEstado().equals(estadoAnterior)) {
            historialService.registrar(obj, "Estado cambiado de " + etiqueta(estadoAnterior) + " a " + etiqueta(obj.getEstado()));
        }
        auditoriaService.registrar("ACTUALIZAR", "ReporteIncidente", "Reporte ID " + obj.getId() + " - Estado: " + obj.getEstado());
        return ResponseEntity.ok(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class));
    }

    @Operation(summary = "Atender reporte (cambiar estado)", description = "Cambia el estado del reporte y deja constancia de quién lo hizo, cuándo y qué observó. La observación es obligatoria para descartar.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estado actualizado"),
            @ApiResponse(responseCode = "400", description = "Estado inválido o falta la observación"),
            @ApiResponse(responseCode = "404", description = "El reporte no existe")
    })
    @PutMapping("/{id}/estado")
    public ResponseEntity<ReporteIncidenteDTO> cambiarEstado(@PathVariable Integer id, @Valid @RequestBody CambioEstadoReporteDTO dto) throws Exception {
        ReporteIncidente reporte = service.findById(id);
        String observacion = dto.getObservacion() == null ? "" : dto.getObservacion().trim();
        if (reporte.getEstado().equals(dto.getEstado())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El reporte ya está en estado " + etiqueta(dto.getEstado()));
        }
        if ("DESCARTADO".equals(dto.getEstado()) && observacion.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Indique el motivo por el que se descarta el reporte");
        }
        String estadoAnterior = reporte.getEstado();
        String derivacion = "";
        if (dto.getIdPuntoAyuda() != null) {
            if (!"ATENDIDO".equals(dto.getEstado())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El albergue solo se indica al marcar el reporte como Atendido");
            }
            PuntoAyuda punto = puntoAyudaRepo.findById(dto.getIdPuntoAyuda())
                    .orElseThrow(() -> new ModelNotFoundException("El punto de ayuda con id " + dto.getIdPuntoAyuda() + " no existe"));
            reporte.setPuntoAyuda(punto);
            derivacion = ". Afectados derivados a " + punto.getNombre();
        }
        reporte.setEstado(dto.getEstado());
        ReporteIncidente obj = service.update(id, reporte);
        String paso = "Estado cambiado de " + etiqueta(estadoAnterior) + " a " + etiqueta(obj.getEstado());
        historialService.registrar(obj, (observacion.isEmpty() ? paso : paso + ": " + observacion) + derivacion);
        auditoriaService.registrar("ACTUALIZAR", "ReporteIncidente", "Reporte ID " + obj.getId() + " - Estado: " + obj.getEstado());
        return ResponseEntity.ok(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class));
    }

    @Operation(summary = "Despachar brigada", description = "El operador envía una brigada a verificar el incidente. Un reporte pendiente pasa a En atención y el paso queda en el historial.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Brigada asignada"),
            @ApiResponse(responseCode = "400", description = "Falta la brigada o el reporte ya está cerrado"),
            @ApiResponse(responseCode = "404", description = "El reporte o la brigada no existen")
    })
    @PutMapping("/{id}/brigada")
    public ResponseEntity<ReporteIncidenteDTO> despacharBrigada(@PathVariable Integer id, @RequestBody Map<String, Long> body) throws Exception {
        ReporteIncidente reporte = service.findById(id);
        Long idBrigada = body != null ? body.get("idBrigada") : null;
        if (idBrigada == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Seleccione la brigada que se envía");
        }
        if (!"PENDIENTE".equals(reporte.getEstado()) && !"EN_ATENCION".equals(reporte.getEstado())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El reporte ya está cerrado; reábralo para enviar una brigada");
        }
        Brigada brigada = brigadaRepo.findById(idBrigada)
                .orElseThrow(() -> new ModelNotFoundException("La brigada con id " + idBrigada + " no existe"));
        if (brigada.getId().equals(reporte.getBrigada() != null ? reporte.getBrigada().getId() : null)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Esa brigada ya está asignada al reporte");
        }
        String accion = reporte.getBrigada() == null ? "Se envió la " : "Se cambió la brigada a la ";
        reporte.setBrigada(brigada);
        // Enviar una brigada significa que el reporte ya se está atendiendo
        if ("PENDIENTE".equals(reporte.getEstado())) {
            reporte.setEstado("EN_ATENCION");
        }
        ReporteIncidente obj = service.update(id, reporte);
        historialService.registrar(obj, accion + brigada.getNombre() + " (" + brigada.getTipo() + ") a verificar el incidente");
        auditoriaService.registrar("ACTUALIZAR", "ReporteIncidente", "Reporte ID " + obj.getId() + " - Brigada ID " + brigada.getId());
        return ResponseEntity.ok(reporteIncidenteMapper.map(obj, ReporteIncidenteDTO.class));
    }

    @Operation(summary = "Historial del reporte", description = "Pasos del reporte en orden: estado, usuario que lo atendió, fecha y observación.")
    @ApiResponse(responseCode = "200", description = "Historial obtenido con éxito")
    @GetMapping("/{id}/historial")
    public ResponseEntity<List<HistorialReporte>> historial(@PathVariable Integer id) throws Exception {
        service.findById(id); // 404 si el reporte no existe
        return ResponseEntity.ok(historialService.listar(id));
    }

    @Operation(summary = "Seguimiento público del reporte", description = "El ciudadano consulta con el número de su reporte en qué estado está. No incluye datos personales.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Seguimiento obtenido con éxito"),
            @ApiResponse(responseCode = "404", description = "No existe un reporte con ese número")
    })
    @GetMapping("/seguimiento/{id}")
    public ResponseEntity<SeguimientoReporteDTO> seguimiento(@PathVariable Integer id) throws Exception {
        ReporteIncidente r = service.findById(id);
        List<SeguimientoReporteDTO.Paso> pasos = historialService.listar(id).stream()
                .map(h -> new SeguimientoReporteDTO.Paso(h.getEstado(), h.getObservacion(), h.getFecha()))
                .toList();
        // Reportes creados antes de que existiera el historial: se agrega su registro como primer paso
        if (pasos.isEmpty() || !"PENDIENTE".equals(pasos.get(0).estado())) {
            List<SeguimientoReporteDTO.Paso> conInicio = new java.util.ArrayList<>();
            conInicio.add(new SeguimientoReporteDTO.Paso("PENDIENTE", "Reporte recibido", r.getFecha()));
            conInicio.addAll(pasos);
            pasos = conInicio;
        }
        List<SeguimientoReporteDTO.AlertaEmitida> alertas = alertaService.findByReporteOrigen(id).stream()
                .map(a -> new SeguimientoReporteDTO.AlertaEmitida(a.getIdAlerta(),
                        a.getNivel() != null ? a.getNivel().getNombre() : null,
                        a.getNivel() != null ? a.getNivel().getCodigo() : null,
                        a.isEnabled(), a.getFechaEmision()))
                .toList();
        String zona = r.getZona() != null ? r.getZona().getNombre() : null;
        String distrito = r.getZona() != null ? r.getZona().getDistrito() : null;
        String brigada = r.getBrigada() != null ? r.getBrigada().getNombre() : null;
        SeguimientoReporteDTO.PuntoDerivacion punto = r.getPuntoAyuda() != null
                ? new SeguimientoReporteDTO.PuntoDerivacion(r.getPuntoAyuda().getNombre(), r.getPuntoAyuda().getDireccion())
                : null;
        return ResponseEntity.ok(new SeguimientoReporteDTO(r.getId(), zona, distrito, r.getFecha(), r.getEstado(), pasos, alertas, brigada, punto));
    }

    // Nombre legible del estado para el historial
    private String etiqueta(String estado) {
        if (estado == null) return "-";
        return switch (estado) {
            case "PENDIENTE" -> "Pendiente";
            case "EN_ATENCION" -> "En atención";
            case "ATENDIDO" -> "Atendido";
            case "DESCARTADO" -> "Descartado";
            default -> estado;
        };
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
        service.findById(id); // 404 si no existe, antes de tocar el historial
        historialService.eliminarDeReporte(id);
        alertaService.desvincularReporte(id);
        service.delete(id);
        auditoriaService.registrar("ELIMINAR", "ReporteIncidente", "Reporte ID " + id);
        return ResponseEntity.noContent().build(); // 204
    }
}
