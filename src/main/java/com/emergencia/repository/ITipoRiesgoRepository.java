package com.emergencia.repository;

import com.emergencia.model.TipoRiesgo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITipoRiesgoRepository extends JpaRepository<TipoRiesgo, Long> {
}
