package com.emergencia.dto;

import com.emergencia.model.ZonaRiesgo;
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
public class ReporteIncidenteDTO {

    private Integer id;

    @NotNull(message = "La zona de riesgo es obligatoria")
    private ZonaRiesgo zona;

    @NotBlank(message = "El nombre del ciudadano es obligatorio")
    @Size(min = 2, max = 80, message = "El nombre debe tener entre 2 y 80 caracteres")
    private String nombreCiudadano;

    @NotBlank(message = "El apellido del ciudadano es obligatorio")
    @Size(min = 2, max = 80, message = "El apellido debe tener entre 2 y 80 caracteres")
    private String apellidoCiudadano;

    @Size(max = 20, message = "El documento no debe superar los 20 caracteres")
    private String documentoCiudadano;

    @Size(max = 20, message = "El teléfono no debe superar los 20 caracteres")
    private String telefonoCiudadano;

    @NotBlank(message = "La descripción del incidente es obligatoria")
    @Size(min = 5, max = 500, message = "La descripción debe tener entre 5 y 500 caracteres")
    private String descripcion;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fecha;

    private String estado;
}
