package com.emergencia.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// Cada fila es un paso del recorrido de un reporte ciudadano: quién hizo qué y cuándo.
// Se guarda aparte de la auditoría porque aquí se consulta por reporte, no por texto libre.
@Entity
@Table(name = "historial_reporte")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class HistorialReporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @Column(name = "id_historial")
    private Long id;

    // No se envía en el JSON: el historial siempre se pide a partir del reporte
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "id_reporte", nullable = false, foreignKey = @ForeignKey(name = "FK_HISTORIAL_REPORTE"))
    private ReporteIncidente reporte;

    @Column(nullable = false, length = 20)
    private String estado;

    // userName del operador, o PUBLICO si lo registró el ciudadano desde el portal
    @Column(nullable = false, length = 80)
    private String usuario;

    @Column(nullable = false, length = 300)
    private String observacion;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(nullable = false)
    private LocalDateTime fecha;
}
