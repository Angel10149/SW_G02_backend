package com.emergencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "voluntario")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Voluntario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @Column(name = "id_voluntario")
    private Long id;

    @Column(nullable = false, length = 80)
    private String nombre;

    @Column(nullable = false, length = 80)
    private String apellido;

    @Column(nullable = true, unique = true, length = 20)
    private String documento;

    @Column(length = 20)
    private String telefono;

    @Column(nullable = false, length = 80)
    private String especialidad;

    @Column(nullable = false, length = 120)
    private String ubicacion;

    @Column(name = "mayor_edad", nullable = false)
    private Boolean mayorEdad;

    @ManyToOne
    @JoinColumn(name = "id_brigada", nullable = true, foreignKey = @ForeignKey(name = "FK_VOLUNTARIO_BRIGADA"))
    private Brigada brigada;

    // Proceso de la postulación: POSTULADO -> APROBADO (con brigada) o RECHAZADO.
    // Las columnas son opcionales para no romper los registros que ya existían.
    @Column(name = "estado_postulacion", length = 20)
    private String estadoPostulacion;

    // userName del operador que aprobó o rechazó, y cuándo
    @Column(name = "evaluado_por", length = 80)
    private String evaluadoPor;

    @Column(name = "fecha_evaluacion")
    private LocalDateTime fechaEvaluacion;

    @Column(name = "observacion_evaluacion", length = 200)
    private String observacionEvaluacion;
}
