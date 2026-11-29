package com.emergencia.controller;

import com.emergencia.dto.EvaluacionPostulacionDTO;
import com.emergencia.dto.SeguimientoPostulacionDTO;
import com.emergencia.dto.VoluntarioDTO;
import com.emergencia.model.Voluntario;
import com.emergencia.service.IVoluntarioService;
import com.emergencia.service.implementation.AuditoriaService;
import com.emergencia.service.implementation.VoluntarioService;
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
@RequestMapping("/v1/voluntario")
@RequiredArgsConstructor
@Tag(name = "Voluntarios", description = "Operaciones permitidas sobre la entidad Voluntario")
public class VoluntarioController {

    private final IVoluntarioService service;
    private final AuditoriaService auditoriaService;

    @Qualifier("VoluntarioMapper")
    private final ModelMapper modelMapper;

    @Operation(summary = "Listar voluntarios", description = "Retorna todos los voluntarios registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<VoluntarioDTO>> findAll() throws Exception {
        List<VoluntarioDTO> list = service.findAll().stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Listar voluntarios con paginación", description = "Retorna una página de voluntarios.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<VoluntarioDTO>> listPage(Pageable pageable) throws Exception {
        Page<VoluntarioDTO> page = service.listPage(pageable).map(this::convertToDTO);
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Obtener voluntario por ID", description = "Busca y retorna los detalles de un voluntario usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Voluntario encontrado con éxito"),
            @ApiResponse(responseCode = "404", description = "El voluntario solicitado no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<VoluntarioDTO> findById(@PathVariable Long id) throws Exception {
        Voluntario obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @Operation(summary = "Listar voluntarios por brigada", description = "Retorna todos los voluntarios asignados a una brigada específica.")
    @ApiResponse(responseCode = "200", description = "Voluntarios de la brigada obtenidos con éxito")
    @GetMapping("/brigada/{idBrigada}")
    public ResponseEntity<List<VoluntarioDTO>> findByBrigada(@PathVariable Long idBrigada) throws Exception {
        List<VoluntarioDTO> list = service.findByBrigada(idBrigada).stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list);
    }

    @Operation(summary = "Buscar voluntario por documento", description = "Busca y retorna un voluntario a partir de su documento de identidad.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Voluntario encontrado con éxito"),
            @ApiResponse(responseCode = "404", description = "No se encontró voluntario con el documento indicado")
    })
    @GetMapping("/documento/{documento}")
    public ResponseEntity<VoluntarioDTO> findByDocumento(@PathVariable String documento) throws Exception {
        Voluntario obj = service.findByDocumento(documento);
        if (obj == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @Operation(summary = "Postular como voluntario", description = "Registro público de un ciudadano como voluntario sin brigada asignada.")
    @ApiResponse(responseCode = "201", description = "Postulación registrada con éxito")
    @PostMapping("/postular")
    public ResponseEntity<VoluntarioDTO> postular(@Valid @RequestBody VoluntarioDTO dto) throws Exception {
        Voluntario entity = convertToEntity(dto);
        entity.setId(null);
        Voluntario obj = service.postular(entity);
        auditoriaService.registrar("POSTULAR", "Voluntario", "Postulación Voluntario ID " + obj.getId() + " - Documento: " + obj.getDocumento());
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/v1/voluntario/{id}")
                .buildAndExpand(obj.getId())
                .toUri();
        return ResponseEntity.created(location).body(convertToDTO(obj));
    }

    @Operation(summary = "Registrar voluntario", description = "Crea un nuevo voluntario asignado a una brigada.")
    @ApiResponse(responseCode = "201", description = "Voluntario creado con éxito")
    @PostMapping
    public ResponseEntity<VoluntarioDTO> save(@Valid @RequestBody VoluntarioDTO dto) throws Exception {
        Voluntario entity = convertToEntity(dto);
        entity.setId(null);
        Voluntario obj = service.save(entity);
        auditoriaService.registrar("CREAR", "Voluntario", "Voluntario ID " + obj.getId() + " - Documento: " + obj.getDocumento());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId())
                .toUri();
        return ResponseEntity.created(location).body(convertToDTO(obj));
    }

    @Operation(summary = "Actualizar voluntario", description = "Modifica los datos de un voluntario existente.")
    @ApiResponse(responseCode = "200", description = "Voluntario actualizado con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<VoluntarioDTO> update(@PathVariable Long id, @Valid @RequestBody VoluntarioDTO dto) throws Exception {
        Voluntario entity = convertToEntity(dto);
        entity.setId(id);
        Voluntario obj = service.update(id, entity);
        auditoriaService.registrar("ACTUALIZAR", "Voluntario", "Voluntario ID " + obj.getId() + " - Documento: " + obj.getDocumento());
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @Operation(summary = "Seguimiento público de la postulación", description = "El ciudadano consulta con su número de postulación si fue aprobado y a qué brigada lo asignaron. No incluye datos personales.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Seguimiento obtenido con éxito"),
            @ApiResponse(responseCode = "404", description = "No existe una postulación con ese número")
    })
    @GetMapping("/seguimiento/{id}")
    public ResponseEntity<SeguimientoPostulacionDTO> seguimiento(@PathVariable Long id) throws Exception {
        Voluntario v = service.findById(id);
        String estado = VoluntarioService.estadoDe(v);
        // La brigada solo se informa si está aprobado
        boolean aprobado = VoluntarioService.APROBADO.equals(estado) && v.getBrigada() != null;
        String brigada = aprobado ? v.getBrigada().getNombre() : null;
        String zona = aprobado && v.getBrigada().getZona() != null ? v.getBrigada().getZona().getNombre() : null;
        return ResponseEntity.ok(new SeguimientoPostulacionDTO(v.getId(), estado, brigada, zona, v.getFechaEvaluacion()));
    }

    @Operation(summary = "Aprobar postulación", description = "El operador acepta al voluntario y lo asigna a una brigada. Queda registrado quién lo aprobó y cuándo.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Postulación aprobada"),
            @ApiResponse(responseCode = "400", description = "Falta la brigada o ya estaba aprobada"),
            @ApiResponse(responseCode = "404", description = "El voluntario o la brigada no existen")
    })
    @PutMapping("/{id}/aprobar")
    public ResponseEntity<VoluntarioDTO> aprobar(@PathVariable Long id, @Valid @RequestBody EvaluacionPostulacionDTO dto) throws Exception {
        Voluntario obj = service.aprobar(id, dto.getIdBrigada(), dto.getObservacion());
        auditoriaService.registrar("APROBAR", "Voluntario", "Voluntario ID " + obj.getId() + " asignado a brigada ID " + obj.getBrigada().getId());
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @Operation(summary = "Rechazar postulación", description = "El operador rechaza la postulación indicando el motivo.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Postulación rechazada"),
            @ApiResponse(responseCode = "400", description = "Falta el motivo o ya estaba rechazada"),
            @ApiResponse(responseCode = "404", description = "El voluntario no existe")
    })
    @PutMapping("/{id}/rechazar")
    public ResponseEntity<VoluntarioDTO> rechazar(@PathVariable Long id, @Valid @RequestBody EvaluacionPostulacionDTO dto) throws Exception {
        Voluntario obj = service.rechazar(id, dto.getObservacion());
        auditoriaService.registrar("RECHAZAR", "Voluntario", "Voluntario ID " + obj.getId());
        return ResponseEntity.ok(convertToDTO(obj));
    }

    @Operation(summary = "Eliminar voluntario", description = "Elimina un voluntario por su identificador.")
    @ApiResponse(responseCode = "204", description = "Voluntario eliminado con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        service.delete(id);
        auditoriaService.registrar("ELIMINAR", "Voluntario", "Voluntario ID " + id);
        return ResponseEntity.noContent().build();
    }

    private Voluntario convertToEntity(VoluntarioDTO dto) {
        return modelMapper.map(dto, Voluntario.class);
    }

    private VoluntarioDTO convertToDTO(Voluntario obj) {
        VoluntarioDTO dto = modelMapper.map(obj, VoluntarioDTO.class);
        // Los registros antiguos sin estado se muestran con el estado que les corresponde
        dto.setEstadoPostulacion(VoluntarioService.estadoDe(obj));
        return dto;
    }
}
