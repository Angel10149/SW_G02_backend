package com.emergencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "reporteIncidente")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ReporteIncidente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "idZona", nullable = false, foreignKey = @ForeignKey(name = "FK_REPORTE_INCIDENTE_ZONARIESGO"))
    private ZonaRiesgo zona;

    @Column(nullable = false, length = 80)
    private String nombreCiudadano;

    @Column(nullable = false, length = 80)
    private String apellidoCiudadano;

    @Column(length = 20)
    private String documentoCiudadano;

    @Column(length = 20)
    private String telefonoCiudadano;

    @Column(nullable = false, length = 500)
    private String descripcion;

    @Column(nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();

    @Column(nullable = false, length = 20)
    private String estado = "PENDIENTE";

    // Brigada que el operador envió a verificar el incidente (opcional)
    @ManyToOne
    @JoinColumn(name = "id_brigada", nullable = true, foreignKey = @ForeignKey(name = "FK_REPORTE_BRIGADA"))
    private Brigada brigada;

    // Albergue o punto de ayuda al que se derivó a los afectados al cerrar el reporte (opcional)
    @ManyToOne
    @JoinColumn(name = "id_punto_ayuda", nullable = true, foreignKey = @ForeignKey(name = "FK_REPORTE_PUNTO_AYUDA"))
    private PuntoAyuda puntoAyuda;

    @PrePersist
    public void prePersist() {
        if (this.fecha == null) {
            this.fecha = LocalDateTime.now();
        }
        if (this.estado == null || this.estado.isBlank()) {
            this.estado = "PENDIENTE";
        }
    }
}
