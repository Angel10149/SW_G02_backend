package com.emergencia.dto;

import com.emergencia.model.NivelRiesgo;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ZonaRiesgoDTO {
    private Integer idZona;

    @NotBlank
    @Size(min = 3, max = 120)
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "El nombre debe contener letras")
    private String nombre;

    @NotBlank
    @Size(min = 3, max = 100)
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "El distrito debe contener letras")
    private String distrito;

    @NotNull
    private NivelRiesgo nivelRiesgo;

    @Min(0)
    @Max(value = 10000000, message = "La población estimada no puede superar 10000000")
    private Integer poblacionEstimada;

    @DecimalMin(value = "-90.0")
    @DecimalMax(value = "90.0")
    private Double latitud;

    @DecimalMin(value = "-180.0")
    @DecimalMax(value = "180.0")
    private Double longitud;
}
