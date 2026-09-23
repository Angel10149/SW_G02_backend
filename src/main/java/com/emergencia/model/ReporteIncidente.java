package com.emergencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "reporteIncidente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReporteIncidente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idZona", nullable = false)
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
}
