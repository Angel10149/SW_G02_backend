package com.emergencia.dto;

import com.emergencia.model.Brigada;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoluntarioDTO {

    private Long id;

    @NotBlank(message = "El nombre del voluntario es obligatorio")
    @Size(min = 2, max = 80, message = "El nombre debe tener entre 2 y 80 caracteres")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][A-Za-zÁÉÍÓÚÜÑáéíóúüñ '.-]*$", message = "El nombre solo debe contener letras")
    private String nombre;

    @NotBlank(message = "El apellido del voluntario es obligatorio")
    @Size(min = 2, max = 80, message = "El apellido debe tener entre 2 y 80 caracteres")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][A-Za-zÁÉÍÓÚÜÑáéíóúüñ '.-]*$", message = "El apellido solo debe contener letras")
    private String apellido;

    @Pattern(regexp = "^(|[0-9]{8}|[A-Za-z0-9]{9,12})$", message = "El documento debe ser un DNI de 8 dígitos o un carné de extranjería de 9 a 12 caracteres")
    private String documento;

    // Si se llena, debe tener al menos un dígito (evita "+-()" o solo espacios)
    @Pattern(regexp = "^$|^(?=.*[0-9])[0-9+()\\-\\s]+$", message = "El teléfono solo debe contener números o caracteres válidos (+, -, espacios)")
    @Size(max = 20, message = "El teléfono no debe superar los 20 caracteres")
    private String telefono;

    @NotBlank(message = "La especialidad es obligatoria")
    @Size(max = 80, message = "La especialidad no debe superar los 80 caracteres")
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "La especialidad debe contener letras")
    private String especialidad;

    @NotBlank(message = "La ubicación es obligatoria")
    @Size(max = 120, message = "La ubicación no debe superar los 120 caracteres")
    @Pattern(regexp = "^[\\s\\S]*[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][\\s\\S]*$", message = "La ubicación debe contener letras")
    private String ubicacion;

    @NotNull(message = "Debe confirmar que es mayor de edad")
    @AssertTrue(message = "El voluntario debe ser mayor de edad")
    private Boolean mayorEdad;

    private Brigada brigada;

    // Los cuatro campos siguientes los asigna el servidor; lo que envíe el cliente se ignora
    private String estadoPostulacion;

    private String evaluadoPor;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaEvaluacion;

    private String observacionEvaluacion;
}
