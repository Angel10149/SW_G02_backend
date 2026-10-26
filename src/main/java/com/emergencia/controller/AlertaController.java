package com.emergencia.controller;

import com.emergencia.dto.AlertaDTO;
import com.emergencia.model.Alerta;
import com.emergencia.service.IAlertaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/Alerta")
@RequiredArgsConstructor
public class AlertaController {
    private final IAlertaService service;

    @Qualifier("AlertaMapper")
    private final ModelMapper alertaMapper;

    @GetMapping
    private ResponseEntity<List<AlertaDTO>> findAll() throws Exception {
        List<AlertaDTO> list = service.findAll().stream()
                .map(alerta -> alertaMapper.map(alerta, AlertaDTO.class))
                .toList();
        return ResponseEntity.ok(list); // 200
    }

    @GetMapping("/{id}")
    private ResponseEntity<AlertaDTO> findById(@PathVariable Integer id) throws Exception {
        Alerta obj = service.findById(id);
        return ResponseEntity.ok(alertaMapper.map(obj, AlertaDTO.class)); // 200
    }

    @PostMapping
    private ResponseEntity<AlertaDTO> save(@RequestBody AlertaDTO dto) throws Exception {
        Alerta alerta = alertaMapper.map(dto, Alerta.class);
        alerta.setIdAlerta(null);
        Alerta obj = service.save(alerta);
        return new ResponseEntity<>(alertaMapper.map(obj, AlertaDTO.class), HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    private ResponseEntity<AlertaDTO> update(@PathVariable Integer id, @RequestBody AlertaDTO dto) throws Exception {
        Alerta alerta = alertaMapper.map(dto, Alerta.class);
        alerta.setIdAlerta(id);
        Alerta obj = service.update(id, alerta);
        return ResponseEntity.ok(alertaMapper.map(obj, AlertaDTO.class));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Integer id) throws Exception{
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
