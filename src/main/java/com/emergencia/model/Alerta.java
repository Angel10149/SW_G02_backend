package com.emergencia.model;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "alerta")
public class Alerta {

    @Id
    @EqualsAndHashCode.Include
    private Integer idAlerta;

    @ManyToOne // FK
    @JoinColumn(name="idZona", nullable = false, foreignKey = @ForeignKey( name="FK_ALERTA_ZONARIESGO"))
    private ZonaRiesgo zonaRiesgo;

    @ManyToOne // FK
    @JoinColumn(name="id_tipo_riesgo", nullable = false, foreignKey = @ForeignKey( name="FK_TIPO_RIESGO"))
    private TipoRiesgo tipoRiesgo;

    @ManyToOne // FK
    @JoinColumn(name="idUsuario", nullable = false, foreignKey = @ForeignKey( name="FK_ALERTA_USUARIO"))
    private Usuario usuario;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name="nivelAlerta",
            joinColumns = @JoinColumn(name = "idAlerta", referencedColumnName = "idAlerta"),
            inverseJoinColumns = @JoinColumn(name="idNivel", referencedColumnName = "idNivel")
    )
    private List<Nivel> niveles;

    @Column(nullable = false, length = 120)
    private String descripcion;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(nullable = false)
    private LocalDateTime fechaEmision;

    @Column(nullable = false)
    private boolean enabled;
}
