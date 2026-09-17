//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.emergencia.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Generated;

@Entity
@Table(
        name = "estacion_monitoreo"
)
public class EstacionMonitoreo {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    @Column(
            name = "id_estacion"
    )
    private Long id;
    @Column(
            nullable = false,
            length = 120
    )
    private @NotBlank(
            message = "El nombre es obligatorio"
    ) String nombre;
    @Enumerated(EnumType.STRING)
    @Column(
            nullable = false,
            length = 30
    )
    private @NotNull(
            message = "El tipo de estacion es obligatorio"
    ) TipoEstacion tipo;
    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "id_zona",
            nullable = false
    )
    private @NotNull(
            message = "La zona es obligatoria"
    ) ZonaRiesgo zona;

    @Generated
    public Long getId() {
        return this.id;
    }

    @Generated
    public String getNombre() {
        return this.nombre;
    }

    @Generated
    public TipoEstacion getTipo() {
        return this.tipo;
    }

    @Generated
    public ZonaRiesgo getZona() {
        return this.zona;
    }

    @Generated
    public void setId(final Long id) {
        this.id = id;
    }

    @Generated
    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    @Generated
    public void setTipo(final TipoEstacion tipo) {
        this.tipo = tipo;
    }

    @Generated
    public void setZona(final ZonaRiesgo zona) {
        this.zona = zona;
    }

    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof EstacionMonitoreo)) {
            return false;
        } else {
            EstacionMonitoreo other = (EstacionMonitoreo)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$id = this.getId();
                Object other$id = other.getId();
                if (this$id == null) {
                    if (other$id != null) {
                        return false;
                    }
                } else if (!this$id.equals(other$id)) {
                    return false;
                }

                Object this$nombre = this.getNombre();
                Object other$nombre = other.getNombre();
                if (this$nombre == null) {
                    if (other$nombre != null) {
                        return false;
                    }
                } else if (!this$nombre.equals(other$nombre)) {
                    return false;
                }

                Object this$tipo = this.getTipo();
                Object other$tipo = other.getTipo();
                if (this$tipo == null) {
                    if (other$tipo != null) {
                        return false;
                    }
                } else if (!this$tipo.equals(other$tipo)) {
                    return false;
                }

                Object this$zona = this.getZona();
                Object other$zona = other.getZona();
                if (this$zona == null) {
                    if (other$zona != null) {
                        return false;
                    }
                } else if (!this$zona.equals(other$zona)) {
                    return false;
                }

                return true;
            }
        }
    }

    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof EstacionMonitoreo;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $nombre = this.getNombre();
        result = result * 59 + ($nombre == null ? 43 : $nombre.hashCode());
        Object $tipo = this.getTipo();
        result = result * 59 + ($tipo == null ? 43 : $tipo.hashCode());
        Object $zona = this.getZona();
        result = result * 59 + ($zona == null ? 43 : $zona.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        Long var10000 = this.getId();
        return "EstacionMonitoreo(id=" + var10000 + ", nombre=" + this.getNombre() + ", tipo=" + String.valueOf(this.getTipo()) + ", zona=" + String.valueOf(this.getZona()) + ")";
    }

    @Generated
    public EstacionMonitoreo() {
    }

    @Generated
    public EstacionMonitoreo(final Long id, final String nombre, final TipoEstacion tipo, final ZonaRiesgo zona) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.zona = zona;
    }
}
