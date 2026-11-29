package com.emergencia.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "alerta")
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idAlerta;

    @ManyToOne
    @JoinColumn(name = "idZona", nullable = false, foreignKey = @ForeignKey(name = "FK_ALERTA_ZONARIESGO"))
    private ZonaRiesgo zonaRiesgo;

    @ManyToOne
    @JoinColumn(name = "id_tipo_riesgo", nullable = false, foreignKey = @ForeignKey(name = "FK_TIPO_RIESGO"))
    private TipoRiesgo tipoRiesgo;

    @ManyToOne
    @JoinColumn(name = "idUsuario", nullable = false, foreignKey = @ForeignKey(name = "FK_ALERTA_USUARIO"))
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "idNivel", nullable = false, foreignKey = @ForeignKey(name = "FK_ALERTA_NIVEL"))
    private Nivel nivel;

    @Column(nullable = false, length = 500)
    private String descripcion;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(nullable = false)
    private LocalDateTime fechaEmision = LocalDateTime.now();

    @Column(nullable = false)
    private boolean enabled = true;

    // Reporte ciudadano que originó la alerta (opcional: una alerta también puede salir de una lectura)
    @ManyToOne
    @JoinColumn(name = "id_reporte_origen", nullable = true, foreignKey = @ForeignKey(name = "FK_ALERTA_REPORTE_ORIGEN"))
    private ReporteIncidente reporteOrigen;

    // Lectura de monitoreo que superó el umbral y originó la alerta (opcional)
    @ManyToOne
    @JoinColumn(name = "id_lectura_origen", nullable = true, foreignKey = @ForeignKey(name = "FK_ALERTA_LECTURA_ORIGEN"))
    private LecturaMonitoreo lecturaOrigen;

    @PrePersist
    public void prePersist() {
        if (this.fechaEmision == null) {
            this.fechaEmision = LocalDateTime.now();
        }
    }
}
