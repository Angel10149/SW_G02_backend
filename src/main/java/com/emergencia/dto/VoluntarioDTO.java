package com.emergencia.dto;

import com.emergencia.model.Brigada;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoluntarioDTO {

    private Long id;

    private String nombre;

    private String apellido;

    private String documento;

    private String telefono;

    private Brigada brigada;
}
