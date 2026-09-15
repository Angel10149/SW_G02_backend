package com.emergencia.service;

import com.emergencia.model.Usuario;

import java.util.List;

public interface IUsuarioService {
Usuario save(Usuario usuario) throws Exception;
    Usuario update(Integer id, Usuario usuario) throws Exception;
    List<Usuario> findAll() throws Exception;
    Usuario findById(Integer id) throws Exception;
    void delete(Integer id) throws Exception;
}
