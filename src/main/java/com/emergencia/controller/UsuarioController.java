package com.emergencia.controller;

import com.emergencia.dto.UsuarioDTO;
import com.emergencia.model.Usuario;
import com.emergencia.service.IUsuarioService;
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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/usuario")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Operaciones permitidas sobre la entidad Usuario")
public class UsuarioController {
    private final IUsuarioService service;
    private final AuditoriaService auditoriaService;

    @Qualifier("UsuarioMapper")
    private final ModelMapper modelMapper;

    @Operation(summary = "Listar usuarios", description = "Retorna todos los usuarios registrados.")
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> findAll() throws Exception {
        List<UsuarioDTO> list = service.findAll().stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list); // 200
    }

    @Operation(summary = "Listar usuarios paginados", description = "Retorna una página de usuarios según los parámetros de paginación.")
    @ApiResponse(responseCode = "200", description = "Página obtenida con éxito")
    @GetMapping("/pageable")
    public ResponseEntity<Page<UsuarioDTO>> listPage(Pageable pageable) throws Exception {
        Page<UsuarioDTO> page = service.listPage(pageable).map(this::convertToDTO);
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Obtener usuario por ID", description = "Busca y retorna los detalles de un usuario usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario encontrado con éxito"),
            @ApiResponse(responseCode = "404", description = "El usuario solicitado no existe")
    })
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> findById(@PathVariable Integer id) throws Exception {
        Usuario obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj)); // 200
    }

    @Operation(summary = "Registrar usuario", description = "Crea un nuevo usuario con su rol asignado.")
    @ApiResponse(responseCode = "201", description = "Usuario creado con éxito")
    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody UsuarioDTO dto) throws Exception {
        Usuario entity = convertToEntity(dto);
        entity.setIdUsuario(null);
        Usuario obj = service.save(entity);
        auditoriaService.registrar("CREAR", "Usuario", "Usuario ID " + obj.getIdUsuario() + " - Username: " + obj.getUserName());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getIdUsuario())
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @Operation(summary = "Actualizar usuario", description = "Modifica los datos de un usuario existente.")
    @ApiResponse(responseCode = "200", description = "Usuario actualizado con éxito")
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> update(@PathVariable Integer id, @Valid @RequestBody UsuarioDTO dto) throws Exception {
        Usuario entity = convertToEntity(dto);
        entity.setIdUsuario(id);
        Usuario obj = service.update(id, entity);
        auditoriaService.registrar("ACTUALIZAR", "Usuario", "Usuario ID " + obj.getIdUsuario() + " - Username: " + obj.getUserName());
        return ResponseEntity.ok(convertToDTO(obj)); // 200
    }

    @Operation(summary = "Eliminar usuario", description = "Elimina un usuario por su identificador.")
    @ApiResponse(responseCode = "204", description = "Usuario eliminado con éxito")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        auditoriaService.registrar("ELIMINAR", "Usuario", "Usuario ID " + id);
        return ResponseEntity.noContent().build(); // 204
    }

    private Usuario convertToEntity(UsuarioDTO dto) throws Exception {
        return modelMapper.map(dto, Usuario.class);
    }

    private UsuarioDTO convertToDTO(Usuario obj) {
        return modelMapper.map(obj, UsuarioDTO.class);
    }
}
