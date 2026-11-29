package com.emergencia.dto;

import com.emergencia.model.Brigada;
import com.emergencia.model.PuntoAyuda;
import com.emergencia.model.ZonaRiesgo;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][A-Za-zÁÉÍÓÚÜÑáéíóúüñ '.-]*$", message = "El nombre solo debe contener letras")
    private String nombreCiudadano;

    @NotBlank(message = "El apellido del ciudadano es obligatorio")
    @Size(min = 2, max = 80, message = "El apellido debe tener entre 2 y 80 caracteres")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][A-Za-zÁÉÍÓÚÜÑáéíóúüñ '.-]*$", message = "El apellido solo debe contener letras")
    private String apellidoCiudadano;

    @Size(max = 20, message = "El documento no debe superar los 20 caracteres")
    // Misma regla que el voluntario: vacío, DNI de 8 dígitos o carné de extranjería de 9 a 12
    @Pattern(regexp = "^(|[0-9]{8}|[A-Za-z0-9]{9,12})$", message = "El documento debe ser un DNI de 8 dígitos o un carné de extranjería de 9 a 12 caracteres")
    private String documentoCiudadano;

    @Size(max = 20, message = "El teléfono no debe superar los 20 caracteres")
    // Misma regla que el voluntario: si se llena, al menos un dígito
    @Pattern(regexp = "^$|^(?=.*[0-9])[0-9+()\\-\\s]+$", message = "El teléfono solo debe contener números o caracteres válidos (+, -, espacios)")
    private String telefonoCiudadano;

    @NotBlank(message = "La descripción del incidente es obligatoria")
    @Size(min = 5, max = 500, message = "La descripción debe tener entre 5 y 500 caracteres")
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "La descripción debe contener letras")
    private String descripcion;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fecha;

    @Pattern(regexp = "^(PENDIENTE|EN_ATENCION|ATENDIDO|DESCARTADO)?$", message = "El estado debe ser PENDIENTE, EN_ATENCION, ATENDIDO o DESCARTADO")
    private String estado;

    // Solo lectura: se asignan con los endpoints de despacho y de cierre, no al editar
    private Brigada brigada;

    private PuntoAyuda puntoAyuda;
}
