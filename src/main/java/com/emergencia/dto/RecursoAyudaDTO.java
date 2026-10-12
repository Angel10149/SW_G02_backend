package com.emergencia.dto;

import com.emergencia.model.PuntoAyuda;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecursoAyudaDTO {

    private Integer idRecursoAyuda;

    private PuntoAyuda puntoAyuda;

    private String nombre;

    private int cantidad;

    private String unidadMedida;
}
