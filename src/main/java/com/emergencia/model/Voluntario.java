package com.emergencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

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

    @Column(nullable = false, unique = true, length = 20)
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
}
