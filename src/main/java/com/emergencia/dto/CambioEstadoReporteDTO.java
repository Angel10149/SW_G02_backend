package com.emergencia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Lo que envía el operador al atender un reporte: el nuevo estado y qué se hizo
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CambioEstadoReporteDTO {

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "^(PENDIENTE|EN_ATENCION|ATENDIDO|DESCARTADO)$", message = "El estado debe ser PENDIENTE, EN_ATENCION, ATENDIDO o DESCARTADO")
    private String estado;

    @Size(max = 300, message = "La observación no debe superar los 300 caracteres")
    private String observacion;

    // Opcional, solo al marcar como Atendido: albergue o punto de ayuda al que se derivó a los afectados
    private Integer idPuntoAyuda;
}
