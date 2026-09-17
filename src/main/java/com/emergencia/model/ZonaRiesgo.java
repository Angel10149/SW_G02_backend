package com.emergencia.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "zona_riesgo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ZonaRiesgo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_zona")
    private Integer id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 120)
    private String nombre;

    @NotBlank(message = "El distrito es obligatorio")
    @Column(nullable = false, length = 100)
    private String distrito;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name="nivelRiesgo",
            joinColumns = @JoinColumn(name = "id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name="idNivelRiesgo", referencedColumnName = "idNivelRiesgo")
    )
    private List<NivelRiesgo> nivelesRiesgo;

    @Column(name = "poblacion_estimada")
    private Integer poblacionEstimada;

    private Double latitud;
    private Double longitud;
}
