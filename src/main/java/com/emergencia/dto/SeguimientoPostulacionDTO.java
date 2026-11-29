package com.emergencia.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

// Vista pública de la postulación: el voluntario ve en qué estado está y a qué brigada lo asignaron,
// sin sus datos personales ni el usuario que lo evaluó.
public record SeguimientoPostulacionDTO(
        Long id,
        String estado,
        String brigada,
        String zonaBrigada,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime fechaEvaluacion
) { }
