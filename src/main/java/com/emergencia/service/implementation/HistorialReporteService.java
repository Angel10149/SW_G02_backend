package com.emergencia.service.implementation;

import com.emergencia.model.HistorialReporte;
import com.emergencia.model.ReporteIncidente;
import com.emergencia.repository.IHistorialReporteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HistorialReporteService {

    private final IHistorialReporteRepository repo;

    // Registra un paso del reporte con el usuario de la sesión (o PUBLICO si no hay sesión)
    public void registrar(ReporteIncidente reporte, String observacion) {
        String texto = observacion == null ? "" : observacion.trim();
        if (texto.length() > 300) {
            texto = texto.substring(0, 300);
        }
        repo.save(new HistorialReporte(null, reporte, reporte.getEstado(), usuarioActual(), texto, LocalDateTime.now()));
    }

    public List<HistorialReporte> listar(Integer idReporte) {
        return repo.findByReporte_IdOrderByFechaAscIdAsc(idReporte);
    }

    @Transactional
    public void eliminarDeReporte(Integer idReporte) {
        repo.deleteByReporteId(idReporte);
    }

    private String usuarioActual() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            return "PUBLICO";
        }
        return auth.getName();
    }
}
