package com.emergencia.service.implementation;

import com.emergencia.model.Auditoria;
import com.emergencia.repository.IAuditoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditoriaService {

    private final IAuditoriaRepository repo;

    public void registrar(String accion, String entidad, String detalle) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String usuario = (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName()))
                ? auth.getName()
                : "PUBLICO";

        String detalleSeguro = detalle != null && detalle.length() > 500
                ? detalle.substring(0, 500)
                : (detalle != null ? detalle : "");

        Auditoria registro = new Auditoria(
                null,
                usuario,
                accion,
                entidad,
                detalleSeguro,
                LocalDateTime.now()
        );
        repo.save(registro);
    }

    public List<Auditoria> findAll() {
        return repo.findAllByOrderByFechaDesc();
    }

    public Page<Auditoria> listPage(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public List<Auditoria> findByEntidad(String entidad) {
        return repo.findByEntidadOrderByFechaDesc(entidad);
    }
}
