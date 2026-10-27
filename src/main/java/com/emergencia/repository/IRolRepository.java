package com.emergencia.repository;

import com.emergencia.model.Rol;

import java.util.Optional;

public interface IRolRepository extends IGenericRepository<Rol, Integer> {
    Optional<Rol> findByCodigo(String codigo);
}
