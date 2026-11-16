package com.emergencia.dto;

import com.emergencia.model.EstacionMonitoreo;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LecturaMonitoreoDTO {

    private Integer idEstacion;

    @NotNull
    private EstacionMonitoreo estacionMonitoreo;

    @NotNull
    private Double valor;

    @NotBlank
    @Size(max = 30)
    private String unidadMedida;

    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fecha;

    private boolean exedeUmbral;
}
