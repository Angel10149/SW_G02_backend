package com.emergencia.dto;

import com.emergencia.model.Rol;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    private Integer idUsuario;

    private String userName;

    private String password;

    private Rol rol;

    private String nombre;

    private String apellido;

    private Boolean enabled;
}
