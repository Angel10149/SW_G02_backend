//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.emergencia.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Generated;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(
        name = "estacionMonitoreo"
)
public class EstacionMonitoreo {
    @Id
    @EqualsAndHashCode.Include
    private Integer idEstacionMonitoreo;

    @Column(nullable = false, length = 120)
    private String nombre;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name="TipoEstacionMonitoreo",
            joinColumns = @JoinColumn(name = "idEstacionMonitoreo", referencedColumnName = "idEstacionMonitoreo"),
            inverseJoinColumns = @JoinColumn(name="idTipo", referencedColumnName = "idTipo")
    )
    private List<Tipo> tipos;

    @ManyToOne // FK
    @JoinColumn(name="idZona", nullable = false, foreignKey = @ForeignKey( name="FK_ESTACION_MONITOREO_ZONARIESGO"))
    private ZonaRiesgo zonaRiesgo;
}