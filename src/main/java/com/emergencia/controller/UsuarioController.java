package com.emergencia.controller;

import com.emergencia.model.Usuario;
import com.emergencia.service.IUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;

@RestController
@RequestMapping("/v1/usuario")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class UsuarioController {
    private final IUsuarioService service;

    @GetMapping
    private ResponseEntity<List<Usuario>> findAll() throws  Exception{
        List<Usuario> list = service.findAll();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<Usuario> findById(@PathVariable Integer id) throws  Exception{
        Usuario obj = service.findById(id);
        return ResponseEntity.ok(obj); // 200
    }

    @PostMapping
    private ResponseEntity<Usuario> save(@RequestBody Usuario usuario) throws Exception{
        Usuario obj = service.save(usuario);
        return new ResponseEntity<>(obj, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<Usuario> update(@PathVariable Integer id, @RequestBody Usuario usuario) throws Exception{
        Usuario obj = service.update(id, usuario);
        return ResponseEntity.ok(obj);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
