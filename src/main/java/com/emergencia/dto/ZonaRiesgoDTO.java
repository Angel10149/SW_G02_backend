package com.emergencia.dto;

import com.emergencia.model.NivelRiesgo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ZonaRiesgoDTO {
    private Integer idZona;

    private String nombre;

    private String distrito;

    private NivelRiesgo nivelRiesgo;

    private Integer poblacionEstimada;

    private Double latitud;

    private Double longitud;
}
