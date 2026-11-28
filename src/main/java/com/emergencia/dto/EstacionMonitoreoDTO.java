package com.emergencia.dto;

import com.emergencia.model.Tipo;
import com.emergencia.model.ZonaRiesgo;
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
public class EstacionMonitoreoDTO {

    private Integer idEstacionMonitoreo;

    @NotBlank
    @Size(min = 3, max = 120)
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "El nombre debe contener letras")
    private String nombre;

    @NotNull
    private Tipo tipo;

    @NotNull
    private ZonaRiesgo zonaRiesgo;
}
