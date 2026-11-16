package com.emergencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "recursoAyuda")
public class RecursoAyuda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idRecursoAyuda;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPuntoAyuda", nullable = false, foreignKey = @ForeignKey(name = "FK_RECURSO_AYUDA_PUNTOAYUDA"))
    private PuntoAyuda puntoAyuda;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false, length = 20)
    private String unidadMedida;
}
