package com.emergencia.controller;

import com.emergencia.dto.UsuarioDTO;
import com.emergencia.model.Usuario;
import com.emergencia.service.IUsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/usuario")
@RequiredArgsConstructor
public class UsuarioController {
    private final IUsuarioService service;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    @GetMapping
    private ResponseEntity<List<UsuarioDTO>> findAll() throws  Exception{
        List<UsuarioDTO> list = service.findAll().stream().map(this::convertToDTO).toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<UsuarioDTO> findById(@PathVariable Integer id) throws  Exception{
        Usuario obj = service.findById(id);
        return ResponseEntity.ok(convertToDTO(obj)); // 200
    }

    @PostMapping
    private ResponseEntity<Void> save(@Valid @RequestBody UsuarioDTO dto) throws Exception{
        Usuario obj = service.save(convertToEntity(dto));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getIdUsuario())
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    private ResponseEntity<UsuarioDTO> update(@Valid @PathVariable Integer id, @RequestBody UsuarioDTO dto) throws Exception{
        Usuario obj = service.update(id, convertToEntity(dto));
        return ResponseEntity.ok(convertToDTO(obj)); // 200
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }

    private Usuario convertToEntity(UsuarioDTO dto) throws Exception{
        return modelMapper.map(dto, Usuario.class);
    }

    private UsuarioDTO convertToDTO(Usuario obj) {
        return modelMapper.map(obj, UsuarioDTO.class);
    }
}
