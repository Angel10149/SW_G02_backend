package com.emergencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "zonaRiesgo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ZonaRiesgo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idZona;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String distrito;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name="nivelZonaRiesgo",
            joinColumns = @JoinColumn(name = "idZona", referencedColumnName = "idZona"),
            inverseJoinColumns = @JoinColumn(name="idNivelRiesgo", referencedColumnName = "idNivelRiesgo")
    )
    private List<NivelRiesgo> nivelesRiesgo;

    private Integer poblacionEstimada;

    private Double latitud;
    private Double longitud;

}

