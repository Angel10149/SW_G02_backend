package com.emergencia.dto;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Decisión del operador sobre una postulación: la brigada (al aprobar) y una observación
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EvaluacionPostulacionDTO {

    private Long idBrigada;

    @Size(max = 200, message = "La observación no debe superar los 200 caracteres")
    private String observacion;
}
