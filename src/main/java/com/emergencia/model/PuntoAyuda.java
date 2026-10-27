package com.emergencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "puntoAyuda")
public class PuntoAyuda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idPuntoAyuda;

    @Column(nullable = false, length = 120)
    private String nombre;

    @ManyToOne // FK
    @JoinColumn(name="idTipoPuntoAyuda", nullable = false, foreignKey = @ForeignKey( name="FK_PUNTO_AYUDA_TIPO_PUNTO_AYUDA"))
    private TipoPuntoAyuda tipoPuntoAyuda;

    @Column(nullable = false, length = 200)
    private String direccion;

    @Column(nullable = false)
    private Integer capacidad;

    @ManyToOne // FK
    @JoinColumn(name="idZona", nullable = false, foreignKey = @ForeignKey( name="FK_ZONA_RIESGO"))
    private ZonaRiesgo zonaRiesgo;
}
