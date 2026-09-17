package com.emergencia.dto;

import com.emergencia.model.EstadoAlerta;
import com.emergencia.model.NivelAlerta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlertaDTO {
    private Long id;

    @NotNull(message = "El id de zona es obligatorio")
    private Long zonaId;
    private String zonaNombre;

    @NotNull(message = "El id de tipo de riesgo es obligatorio")
    private Long tipoRiesgoId;
    private String tipoRiesgoNombre;

    private Long emisorId;
    private String emisorNombreCompleto;

    @NotNull(message = "El nivel de alerta es obligatorio")
    private NivelAlerta nivel;

    @NotBlank(message = "La descripcion es obligatoria")
    private String descripcion;

    private LocalDateTime fechaEmision;
    private EstadoAlerta estado;
}
