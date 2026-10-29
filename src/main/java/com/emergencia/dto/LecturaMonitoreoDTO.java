package com.emergencia.dto;

import com.emergencia.model.EstacionMonitoreo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LecturaMonitoreoDTO {

    private Integer idEstacion;

    private EstacionMonitoreo estacionMonitoreo;

    private double valor;

    private String unidadMedida;

    private LocalDateTime fecha;

    private boolean exedeUmbral;
}

