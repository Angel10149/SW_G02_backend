package com.emergencia.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoRiesgoDTO {

    private Integer id;

    private String nombre;

    private String descripcion;
}