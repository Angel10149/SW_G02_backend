package com.emergencia.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.List;

// Vista pública del reporte para el ciudadano: el estado y los pasos, sin datos personales
// (ni los del ciudadano ni el usuario del operador que lo atendió).
public record SeguimientoReporteDTO(
        Integer id,
        String zona,
        String distrito,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime fecha,
        String estado,
        List<Paso> pasos,
        List<AlertaEmitida> alertas,
        // Nombre de la brigada enviada y albergue al que se derivó (información pública, no personal)
        String brigada,
        PuntoDerivacion puntoAyuda
) {
    public record PuntoDerivacion(String nombre, String direccion) { }

    public record Paso(
            String estado,
            String observacion,
            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime fecha
    ) { }

    public record AlertaEmitida(
            Integer idAlerta,
            String nivel,
            String codigoNivel,
            boolean vigente,
            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss") LocalDateTime fechaEmision
    ) { }
}
