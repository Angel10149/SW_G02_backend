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
@Table(name = "lecturaMonitoreo")
public class LecturaMonitoreo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idEstacion;

    @ManyToOne // FK
    @JoinColumn(name="idEstacionMonitoreo", nullable = false, foreignKey = @ForeignKey( name="FK_ESTACION_MONITOREO"))
    private EstacionMonitoreo estacionMonitoreo;

    @Column(nullable = false)
    private double valor;

    @Column(nullable = false, length = 30)
    private String unidadMedida;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(nullable = false)
    private boolean exedeUmbral;

}
