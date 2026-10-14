package com.emergencia.dto;

import com.emergencia.model.ZonaRiesgo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReporteIncidenteDTO {

    private Integer id;

    private ZonaRiesgo zona;

    private String nombreCiudadano;

    private String apellidoCiudadano;

    private String documentoCiudadano;

    private String telefonoCiudadano;

    private String descripcion;

    private LocalDateTime fecha;

    private String estado;
}