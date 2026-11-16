package com.emergencia.repository;

import com.emergencia.model.Brigada;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IBrigadaRepository extends IGenericRepository<Brigada, Long> {

    @Query("SELECT b FROM Brigada b WHERE b.zona.idZona = :idZona")
    List<Brigada> findByZonaId(@Param("idZona") Integer idZona);

    List<Brigada> findByTipoIgnoreCase(String tipo);
}
