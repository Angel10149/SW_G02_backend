package com.emergencia.dto;

import com.emergencia.model.TipoPuntoAyuda;
import com.emergencia.model.ZonaRiesgo;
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
public class PuntoAyudaDTO {

    private Integer idPuntoAyuda;

    @NotBlank
    @Size(min = 3, max = 120)
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "El nombre debe contener letras")
    private String nombre;

    @NotNull
    private TipoPuntoAyuda tipoPuntoAyuda;

    @NotBlank
    @Size(min = 3, max = 200)
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "La dirección debe contener letras")
    private String direccion;

    @NotNull
    @Min(1)
    @Max(value = 100000, message = "La capacidad no puede superar 100000 personas")
    private Integer capacidad;

    @NotNull
    private ZonaRiesgo zonaRiesgo;
}
