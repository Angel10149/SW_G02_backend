//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.emergencia.model;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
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

    @ManyToOne // FK
    @JoinColumn(name="idTipo", nullable = false, foreignKey = @ForeignKey( name="FK_TIPO_RIESGO"))
    private TipoRiesgo tipoRiesgo;

    private List<Tipo> tipos;

    @ManyToOne //fk
    @JoinColumn(name="idZona", nullable = false, foreignKey = @ForeignKey( name="FK_ESTACION_MONITOREO_ZONARIESGO"))
    private ZonaRiesgo zonaRiesgo;
}