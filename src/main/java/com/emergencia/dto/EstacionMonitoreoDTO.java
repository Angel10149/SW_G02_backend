package com.emergencia.dto;

import com.emergencia.model.Tipo;
import com.emergencia.model.ZonaRiesgo;

import lombok.AllArgsConstructor;
import lombok.Data;

import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstacionMonitoreoDTO {

    private Integer idEstacionMonitoreo;

    private String nombre;

    private Tipo tipo;

    private ZonaRiesgo zonaRiesgo;
}
