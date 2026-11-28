package com.emergencia.dto;

import com.emergencia.model.Rol;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class UsuarioDTO {
    private Integer idUsuario;

    @NotBlank
    @Size(min = 4, max = 60)
    // Sin espacios ni símbolos raros: evita usuarios casi iguales como "admin " o "<b>x</b>"
    @Pattern(regexp = "^[A-Za-z0-9._-]+$", message = "El usuario solo puede tener letras, números, punto, guion o guion bajo, sin espacios")
    private String userName;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Size(min = 6, max = 120)
    private String password;

    @NotNull
    private Rol rol;

    @NotBlank
    @Size(min = 2, max = 60)
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][A-Za-zÁÉÍÓÚÜÑáéíóúüñ '.-]*$", message = "El nombre solo debe contener letras")
    private String nombre;

    @NotBlank
    @Size(min = 2, max = 60)
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚÜÑáéíóúüñ][A-Za-zÁÉÍÓÚÜÑáéíóúüñ '.-]*$", message = "El apellido solo debe contener letras")
    private String apellido;

    @NotNull
    private Boolean enabled;
}
