package com.emergencia.repository;

import com.emergencia.model.HistorialReporte;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IHistorialReporteRepository extends IGenericRepository<HistorialReporte, Long> {

    List<HistorialReporte> findByReporte_IdOrderByFechaAscIdAsc(Integer idReporte);

    // Al eliminar un reporte se borra su historial (si no, la FK impide el borrado)
    @Modifying
    @Query("DELETE FROM HistorialReporte h WHERE h.reporte.id = :idReporte")
    void deleteByReporteId(@Param("idReporte") Integer idReporte);
}
