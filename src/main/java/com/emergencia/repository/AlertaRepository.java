package com.emergencia.repository;

import com.emergencia.model.Alerta;
import com.emergencia.model.EstadoAlerta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {
    List<Alerta> findByEstado(EstadoAlerta estado);
    List<Alerta> findByZonaId(Long zonaId);

    @Query("SELECT a FROM Alerta a WHERE a.fechaEmision BETWEEN :inicio AND :fin")
    List<Alerta> buscarPorPeriodo(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);
}