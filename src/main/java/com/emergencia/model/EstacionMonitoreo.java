package com.emergencia.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "estacionMonitoreo"
)
public class EstacionMonitoreo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idEstacionMonitoreo;

    @Column(nullable = false, length = 120)
    private String nombre;

    @ManyToOne // FK
    @JoinColumn(name="idTipo", nullable = false, foreignKey = @ForeignKey( name="FK_TIPO"))
    private Tipo tipo;


    @ManyToOne //fk
    @JoinColumn(name="idZona", nullable = false, foreignKey = @ForeignKey( name="FK_ESTACION_MONITOREO_ZONARIESGO"))
    private ZonaRiesgo zonaRiesgo;
}