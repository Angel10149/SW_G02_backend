package com.emergencia.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "reporte_incidente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReporteIncidente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reporte")
    private Long id;

    @NotNull(message = "La zona es obligatoria")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_zona", nullable = false)
    private ZonaRiesgo zona;

    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El nombre solo puede contener letras")
    @Column(name = "nombre_ciudadano", nullable = false, length = 80)
    private String nombreCiudadano;

    @NotBlank(message = "El apellido es obligatorio")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El apellido solo puede contener letras")
    @Column(name = "apellido_ciudadano", nullable = false, length = 80)
    private String apellidoCiudadano;

    @Pattern(regexp = "^$|^[0-9]{8}$", message = "El documento debe tener 8 numeros")
    @Column(name = "documento_ciudadano", length = 20)
    private String documentoCiudadano;

    @Pattern(regexp = "^$|^[0-9]{9}$", message = "El telefono debe tener 9 numeros")
    @Column(name = "telefono_ciudadano", length = 20)
    private String telefonoCiudadano;

    @NotBlank(message = "La descripcion es obligatoria")
    @Column(nullable = false, length = 500)
    private String descripcion;

    @Column(nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();

    @Column(nullable = false, length = 20)
    private String estado = "PENDIENTE";
}
