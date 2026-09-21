package com.emergencia.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "voluntario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voluntario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_voluntario")
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El nombre solo puede contener letras")
    @Column(nullable = false, length = 80)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El apellido solo puede contener letras")
    @Column(nullable = false, length = 80)
    private String apellido;

    @NotBlank(message = "El documento es obligatorio")
    @Pattern(regexp = "^[0-9]{8}$", message = "El documento debe tener exactamente 8 numeros")
    @Column(nullable = false, unique = true, length = 20)
    private String documento;

    @Pattern(regexp = "^$|^[0-9]{9}$", message = "El telefono debe tener 9 numeros")
    @Column(length = 20)
    private String telefono;

    @NotNull(message = "La brigada es obligatoria")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_brigada", nullable = false)
    private Brigada brigada;
}
