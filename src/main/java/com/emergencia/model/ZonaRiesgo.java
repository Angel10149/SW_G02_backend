package com.emergencia.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "zona_riesgo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ZonaRiesgo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_zona")
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 120)
    private String nombre;

    @NotBlank(message = "El distrito es obligatorio")
    @Column(nullable = false, length = 100)
    private String distrito;

    @NotNull(message = "El nivel de riesgo es obligatorio")
    @Enumerated(EnumType.STRING)
    //@Column(name = "nivel_riesgo", nullable = false, length = 20)
    //private NivelRiesgo nivelRiesgo;

    @Column(name = "poblacion_estimada")
    private Integer poblacionEstimada;

    private Double latitud;
    private Double longitud;
}
