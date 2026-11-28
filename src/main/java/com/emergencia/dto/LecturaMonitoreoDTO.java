package com.emergencia.dto;

import com.emergencia.model.EstacionMonitoreo;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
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
    // Rango amplio pero realista para lluvia (mm), nivel (m) o caudal (m3/s)
    @DecimalMin(value = "-1000.0", message = "El valor no puede ser menor que -1000")
    @DecimalMax(value = "100000.0", message = "El valor no puede ser mayor que 100000")
    private Double valor;

    @NotBlank
    @Size(max = 30)
    private String unidadMedida;

    @NotNull
    @PastOrPresent(message = "La fecha de la lectura no puede ser futura")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fecha;

    private boolean exedeUmbral;
}
