package com.emergencia.dto;

import com.emergencia.model.TipoPuntoAyuda;
import com.emergencia.model.ZonaRiesgo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PuntoAyudaDTO {

    private Integer idPuntoAyuda;

    private String nombre;

    private TipoPuntoAyuda tipoPuntoAyuda;

    private String direccion;

    private Integer capacidad;

    private ZonaRiesgo zonaRiesgo;
}

