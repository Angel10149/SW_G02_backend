package com.emergencia.dto;

import com.emergencia.model.Nivel;
import com.emergencia.model.TipoRiesgo;
import com.emergencia.model.Usuario;
import com.emergencia.model.ZonaRiesgo;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlertaDTO {

    private Integer idAlerta;

    private ZonaRiesgo zonaRiesgo;

    private TipoRiesgo tipoRiesgo;

    private Usuario usuario;

    private Nivel nivel;

    private String descripcion;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaEmision;

    private boolean enabled;
}
