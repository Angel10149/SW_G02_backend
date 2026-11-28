package com.emergencia.dto;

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
public class BrigadaDTO {

    private Long id;

    @NotBlank(message = "El nombre de la brigada es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre de la brigada debe tener entre 3 y 100 caracteres")
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "El nombre de la brigada debe contener letras")
    private String nombre;

    @NotBlank(message = "El tipo de brigada es obligatorio")
    @Size(min = 2, max = 50, message = "El tipo de brigada debe tener entre 2 y 50 caracteres")
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "El tipo de brigada debe contener letras")
    private String tipo;

    @NotNull(message = "La zona de riesgo asignada es obligatoria")
    private ZonaRiesgo zona;
}
