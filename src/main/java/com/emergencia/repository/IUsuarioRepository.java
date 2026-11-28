package com.emergencia.repository;

import com.emergencia.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

//@Repository
public interface IUsuarioRepository extends IGenericRepository<Usuario, Integer> {
    Optional<Usuario> findByUserName(String userName);

    // Para detectar nombres repetidos sin importar mayúsculas
    Optional<Usuario> findByUserNameIgnoreCase(String userName);
}
