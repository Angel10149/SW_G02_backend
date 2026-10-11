package com.emergencia.repository;

import com.emergencia.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Repository
public interface IUsuarioRepository extends IGenericRepository<Usuario, Integer> {

}
