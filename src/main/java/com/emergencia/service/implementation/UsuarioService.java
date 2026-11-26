package com.emergencia.service.implementation;

import com.emergencia.model.Usuario;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IUsuarioRepository;
import com.emergencia.service.IUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService extends GenericService<Usuario, Integer> implements IUsuarioService {
    private  final IUsuarioRepository repo;
    private final PasswordEncoder passwordEncoder;

    @Override
    protected IGenericRepository<Usuario, Integer> getRepo() {
        return repo;
    }

    @Override
    public Usuario save(Usuario usuario) throws Exception {
        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es obligatoria");
        }
        usuario.setPassword(encode(usuario.getPassword()));
        return super.save(usuario);
    }

    @Override
    public Usuario update(Integer id, Usuario usuario) throws Exception {
        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            Usuario actual = findById(id);
            usuario.setPassword(actual.getPassword());
        } else {
            usuario.setPassword(encode(usuario.getPassword()));
        }
        return super.update(id, usuario);
    }

    // Si ya viene encriptada (BCrypt empieza con $2) no se vuelve a encriptar
    private String encode(String password) {
        return password != null && password.startsWith("$2") ? password : passwordEncoder.encode(password);
    }
}
