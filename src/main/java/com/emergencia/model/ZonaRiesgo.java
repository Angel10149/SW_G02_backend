package com.emergencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "zonaRiesgo")
@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@AllArgsConstructor
public class ZonaRiesgo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idZona;

    @Column(nullable = false, length = 120)
    private String nombre;
    @Column(nullable = false, length = 100)
    private String distrito;

    @ManyToOne // FK
    @JoinColumn(name="idNivelRiesgo", nullable = false, foreignKey = @ForeignKey( name="FK_ZONA_RIESGO_NIVEL_RIESGO"))
    private NivelRiesgo nivelRiesgo;

    private Integer poblacionEstimada;

    private Double latitud;
    private Double longitud;
}
