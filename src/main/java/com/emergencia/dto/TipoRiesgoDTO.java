package com.emergencia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoRiesgoDTO {

    private Integer id;

    @NotBlank(message = "El nombre del tipo de riesgo es obligatorio")
    @Size(min = 3, max = 80, message = "El nombre debe tener entre 3 y 80 caracteres")
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "El nombre debe contener letras")
    private String nombre;

    @Size(max = 255, message = "La descripción no debe superar los 255 caracteres")
    private String descripcion;
}
