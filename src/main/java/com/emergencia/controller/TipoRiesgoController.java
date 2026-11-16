package com.emergencia.controller;

import com.emergencia.dto.TipoRiesgoDTO;
import com.emergencia.model.TipoRiesgo;
import com.emergencia.service.ITipoRiesgoService;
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
@RequestMapping("/v1/tipoRiesgo")
@RequiredArgsConstructor
public class TipoRiesgoController {

    private final ITipoRiesgoService service;

    @Qualifier("TipoRiesgoMapper")
    private final ModelMapper tipoRiesgoMapper;

    @GetMapping
    public ResponseEntity<List<TipoRiesgoDTO>> findAll() throws Exception {
        List<TipoRiesgoDTO> list = service.findAll().stream()
                .map(tipoRiesgo -> tipoRiesgoMapper.map(tipoRiesgo, TipoRiesgoDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/pageable")
    public ResponseEntity<Page<TipoRiesgoDTO>> listPage(Pageable pageable) throws Exception {
        Page<TipoRiesgoDTO> page = service.listPage(pageable)
                .map(tipoRiesgo -> tipoRiesgoMapper.map(tipoRiesgo, TipoRiesgoDTO.class));
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoRiesgoDTO> findById(@PathVariable Integer id) throws Exception {
        TipoRiesgo obj = service.findById(id);
        return ResponseEntity.ok(tipoRiesgoMapper.map(obj, TipoRiesgoDTO.class)); // 200
    }

    @PostMapping
    public ResponseEntity<TipoRiesgoDTO> save(@Valid @RequestBody TipoRiesgoDTO dto) throws Exception {
        TipoRiesgo tipoRiesgo = tipoRiesgoMapper.map(dto, TipoRiesgo.class);
        tipoRiesgo.setId(null);
        TipoRiesgo obj = service.save(tipoRiesgo);
        return new ResponseEntity<>(tipoRiesgoMapper.map(obj, TipoRiesgoDTO.class), HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoRiesgoDTO> update(@PathVariable Integer id, @Valid @RequestBody TipoRiesgoDTO dto) throws Exception {
        TipoRiesgo tipoRiesgo = tipoRiesgoMapper.map(dto, TipoRiesgo.class);
        tipoRiesgo.setId(id);
        TipoRiesgo obj = service.update(id, tipoRiesgo);
        return ResponseEntity.ok(tipoRiesgoMapper.map(obj, TipoRiesgoDTO.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
