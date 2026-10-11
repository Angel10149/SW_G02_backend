package com.emergencia.service.implementation;

import com.emergencia.model.Usuario;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IUsuarioRepository;
import com.emergencia.service.IUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService extends GenericService<Usuario, Integer> implements IUsuarioService {
    private  final IUsuarioRepository repo;
    @Override
    protected IGenericRepository<Usuario, Integer> getRepo() {
        return repo;
    }
}
