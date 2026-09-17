package com.emergencia.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "alerta")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Alerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alerta")
    private Long id;

    @NotNull(message = "La zona es obligatoria")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_zona", nullable = false)
    private ZonaRiesgo zona;

<<<<<<< HEAD
    @ManyToOne // FK
    @JoinColumn(name="id_tipo_riesgo", nullable = false, foreignKey = @ForeignKey( name="FK_TIPO_RIESGO"))
    private TipoRiesgo tipoRiesgo;

    @ManyToOne // FK
    @JoinColumn(name="idUsuario", nullable = false, foreignKey = @ForeignKey( name="FK_ALERTA_USUARIO"))
    private Usuario usuario;
=======
    @NotNull(message = "El tipo de riesgo es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_riesgo", nullable = false)
    private TipoRiesgo tipoRiesgo;
>>>>>>> main

    @NotNull(message = "El emisor es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_emisor", nullable = false)
    private Usuario emisor;

    @NotNull(message = "El nivel de alerta es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private NivelAlerta nivel;

    @NotBlank(message = "La descripcion es obligatoria")
    @Column(nullable = false, length = 500)
    private String descripcion;

    @Column(name = "fecha_emision", nullable = false)
    private LocalDateTime fechaEmision = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoAlerta estado = EstadoAlerta.ACTIVA;
}
