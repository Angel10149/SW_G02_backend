package com.emergencia.dto;

import com.emergencia.model.TipoPuntoAyuda;
import com.emergencia.model.ZonaRiesgo;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PuntoAyudaDTO {

    private Integer idPuntoAyuda;

    @NotBlank
    @Size(min = 3, max = 120)
    private String nombre;

    @NotNull
    private TipoPuntoAyuda tipoPuntoAyuda;

    @NotBlank
    @Size(min = 3, max = 200)
    private String direccion;

    @NotNull
    @Min(1)
    private Integer capacidad;

    @NotNull
    private ZonaRiesgo zonaRiesgo;
}
