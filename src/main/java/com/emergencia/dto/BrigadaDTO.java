package com.emergencia.dto;

import com.emergencia.model.ZonaRiesgo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BrigadaDTO {

    private Long id;

    private String nombre;

    private String tipo;

    private ZonaRiesgo zona;
}
