package com.emergencia.dto;

import com.emergencia.model.LecturaMonitoreo;
import com.emergencia.model.Nivel;
import com.emergencia.model.ReporteIncidente;
import com.emergencia.model.TipoRiesgo;
import com.emergencia.model.Usuario;
import com.emergencia.model.ZonaRiesgo;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlertaDTO {

    private Integer idAlerta;

    @NotNull(message = "La zona de riesgo es obligatoria")
    private ZonaRiesgo zonaRiesgo;

    @NotNull(message = "El tipo de riesgo es obligatorio")
    private TipoRiesgo tipoRiesgo;

    // Lo asigna el servidor con el usuario de la sesión (ya no se toma del cliente)
    private Usuario usuario;

    @NotNull(message = "El nivel de alerta es obligatorio")
    private Nivel nivel;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 5, max = 500, message = "La descripción debe tener entre 5 y 500 caracteres")
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "La descripción debe contener letras")
    private String descripcion;

    // La asigna el servidor al crear la alerta (evita fechas como 2099 o 1900)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaEmision;

    private boolean enabled;

    // Opcional: reporte ciudadano a partir del cual se emitió la alerta
    private ReporteIncidente reporteOrigen;

    // Opcional: lectura de monitoreo que superó el umbral
    private LecturaMonitoreo lecturaOrigen;
}
