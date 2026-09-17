package com.emergencia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IZonaRiesgoRepository extends JpaRepository<ZonaRiesgo, Integer> {

}
