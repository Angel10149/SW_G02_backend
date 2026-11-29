package com.emergencia.service.implementation;

import com.emergencia.model.Rol;
import com.emergencia.model.Usuario;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IRolRepository;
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
    private final IRolRepository rolRepo;

    // Únicos roles con cuenta en el panel
    private static final List<String> ROLES_VALIDOS = List.of("ADMINISTRADOR", "OPERADOR_DEFENSA_CIVIL");

    @Override
    protected IGenericRepository<Usuario, Integer> getRepo() {
        return repo;
    }

    @Override
    public Usuario save(Usuario usuario) throws Exception {
        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es obligatoria");
        }
        validarUserNameUnico(usuario.getUserName(), null);
        validarRol(usuario);
        usuario.setPassword(encode(usuario.getPassword()));
        return super.save(usuario);
    }

    @Override
    public Usuario update(Integer id, Usuario usuario) throws Exception {
        validarUserNameUnico(usuario.getUserName(), id);
        validarRol(usuario);
        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            Usuario actual = findById(id);
            usuario.setPassword(actual.getPassword());
        } else {
            usuario.setPassword(encode(usuario.getPassword()));
        }
        return super.update(id, usuario);
    }

    // Solo Administrador u Operador: el ciudadano no tiene cuenta y no existe el rol brigadista
    private void validarRol(Usuario usuario) {
        Integer idRol = usuario.getRol() != null ? usuario.getRol().getIdRol() : null;
        Rol rol = idRol == null ? null : rolRepo.findById(idRol).orElse(null);
        if (rol == null || !ROLES_VALIDOS.contains(rol.getCodigo())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El rol debe ser Administrador u Operador de Defensa Civil");
        }
        usuario.setRol(rol);
    }

    // El nombre de usuario no se puede repetir, aunque cambien mayúsculas ("Admin" = "admin")
    private void validarUserNameUnico(String userName, Integer idActual) {
        if (userName == null) return;
        repo.findByUserNameIgnoreCase(userName.trim())
                .filter(otro -> !otro.getIdUsuario().equals(idActual))
                .ifPresent(otro -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT,
                            "Ya existe un usuario con el nombre " + otro.getUserName());
                });
    }

    // Si ya viene encriptada (BCrypt empieza con $2) no se vuelve a encriptar
    private String encode(String password) {
        return password != null && password.startsWith("$2") ? password : passwordEncoder.encode(password);
    }
}
