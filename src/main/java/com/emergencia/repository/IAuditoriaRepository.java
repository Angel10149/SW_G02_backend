package com.emergencia.repository;

import com.emergencia.model.Auditoria;

import java.util.List;

public interface IAuditoriaRepository extends IGenericRepository<Auditoria, Long> {
    List<Auditoria> findAllByOrderByFechaDesc();
    List<Auditoria> findByEntidadOrderByFechaDesc(String entidad);
}
