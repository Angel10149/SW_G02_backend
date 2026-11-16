package com.emergencia.repository;

import com.emergencia.model.Voluntario;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IVoluntarioRepository extends IGenericRepository<Voluntario, Long> {

    @Query("SELECT v FROM Voluntario v WHERE v.brigada.id = :idBrigada")
    List<Voluntario> findByBrigadaId(@Param("idBrigada") Long idBrigada);

    Optional<Voluntario> findByDocumento(String documento);
}
