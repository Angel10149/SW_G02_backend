package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.Brigada;
import com.emergencia.model.Voluntario;
import com.emergencia.repository.IBrigadaRepository;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.IVoluntarioRepository;
import com.emergencia.service.IVoluntarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VoluntarioService extends GenericService<Voluntario, Long> implements IVoluntarioService {

    private final IVoluntarioRepository repo;
    private final IBrigadaRepository brigadaRepo;

    @Override
    protected IGenericRepository<Voluntario, Long> getRepo() {
        return repo;
    }

    public static final String POSTULADO = "POSTULADO";
    public static final String APROBADO = "APROBADO";
    public static final String RECHAZADO = "RECHAZADO";

    // Registro desde el panel: si el operador ya le asigna brigada, queda aprobado por él
    @Override
    public Voluntario save(Voluntario voluntario) throws Exception {
        validar(voluntario, null);
        limpiarEvaluacion(voluntario);
        if (voluntario.getBrigada() != null) {
            marcarEvaluado(voluntario, APROBADO, "Registrado y asignado desde el panel");
        } else {
            voluntario.setEstadoPostulacion(POSTULADO);
        }
        return super.save(voluntario);
    }

    // Postulación pública: siempre entra sin brigada y pendiente de revisión
    @Override
    public Voluntario postular(Voluntario voluntario) throws Exception {
        voluntario.setBrigada(null);
        validar(voluntario, null);
        limpiarEvaluacion(voluntario);
        voluntario.setEstadoPostulacion(POSTULADO);
        return super.save(voluntario);
    }

    // Al editar se conserva la evaluación anterior; solo cambia si cambia la brigada
    @Override
    public Voluntario update(Long id, Voluntario voluntario) throws Exception {
        validar(voluntario, id);
        Voluntario actual = findById(id);
        voluntario.setEstadoPostulacion(estadoDe(actual));
        voluntario.setEvaluadoPor(actual.getEvaluadoPor());
        voluntario.setFechaEvaluacion(actual.getFechaEvaluacion());
        voluntario.setObservacionEvaluacion(actual.getObservacionEvaluacion());
        if (voluntario.getBrigada() != null && !APROBADO.equals(voluntario.getEstadoPostulacion())) {
            marcarEvaluado(voluntario, APROBADO, "Brigada asignada al editar el voluntario");
        } else if (voluntario.getBrigada() == null && APROBADO.equals(voluntario.getEstadoPostulacion())) {
            // Un aprobado sin brigada vuelve a la bandeja para que lo reasignen;
            // la evaluación anterior ya no aplica
            voluntario.setEstadoPostulacion(POSTULADO);
            limpiarEvaluacion(voluntario);
        }
        return super.update(id, voluntario);
    }

    @Override
    public Voluntario aprobar(Long id, Long idBrigada, String observacion) throws Exception {
        Voluntario voluntario = findById(id);
        if (APROBADO.equals(estadoDe(voluntario))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La postulación ya está aprobada");
        }
        if (idBrigada == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Seleccione la brigada a la que se asigna el voluntario");
        }
        Brigada brigada = brigadaRepo.findById(idBrigada)
                .orElseThrow(() -> new ModelNotFoundException("La brigada con id " + idBrigada + " no existe"));
        voluntario.setBrigada(brigada);
        marcarEvaluado(voluntario, APROBADO, observacion);
        return repo.save(voluntario);
    }

    @Override
    public Voluntario rechazar(Long id, String observacion) throws Exception {
        Voluntario voluntario = findById(id);
        if (RECHAZADO.equals(estadoDe(voluntario))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La postulación ya está rechazada");
        }
        if (observacion == null || observacion.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Indique el motivo del rechazo");
        }
        voluntario.setBrigada(null);
        marcarEvaluado(voluntario, RECHAZADO, observacion);
        return repo.save(voluntario);
    }

    // Registros anteriores al proceso no tienen estado: con brigada se toman como aprobados
    public static String estadoDe(Voluntario v) {
        if (v.getEstadoPostulacion() != null && !v.getEstadoPostulacion().isBlank()) {
            return v.getEstadoPostulacion();
        }
        return v.getBrigada() != null ? APROBADO : POSTULADO;
    }

    private void marcarEvaluado(Voluntario v, String estado, String observacion) {
        v.setEstadoPostulacion(estado);
        v.setEvaluadoPor(usuarioActual());
        v.setFechaEvaluacion(LocalDateTime.now());
        String texto = observacion == null ? null : observacion.trim();
        v.setObservacionEvaluacion(texto == null || texto.isEmpty() ? null : texto);
    }

    // El cliente no puede fijar quién evaluó ni cuándo
    private void limpiarEvaluacion(Voluntario v) {
        v.setEvaluadoPor(null);
        v.setFechaEvaluacion(null);
        v.setObservacionEvaluacion(null);
    }

    private String usuarioActual() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null ? auth.getName() : "SISTEMA";
    }

    // Reglas del voluntario: si tiene brigada debe existir (404) y el documento no se puede repetir (409)
    private void validar(Voluntario voluntario, Long idActual) {
        if (voluntario.getBrigada() != null && voluntario.getBrigada().getId() != null) {
            Long idBrigada = voluntario.getBrigada().getId();
            if (!brigadaRepo.existsById(idBrigada)) {
                throw new ModelNotFoundException("La brigada con id " + idBrigada + " no existe");
            }
        } else {
            voluntario.setBrigada(null);
        }
        if (voluntario.getDocumento() == null || voluntario.getDocumento().isBlank()) {
            voluntario.setDocumento(null);
        } else {
            voluntario.setDocumento(voluntario.getDocumento().trim());
            repo.findByDocumento(voluntario.getDocumento())
                    .filter(otro -> !otro.getId().equals(idActual))
                    .ifPresent(otro -> {
                        throw new ResponseStatusException(HttpStatus.CONFLICT,
                                "Ya existe un voluntario con el documento " + voluntario.getDocumento());
                    });
        }
    }

    @Override
    public List<Voluntario> findByBrigada(Long idBrigada) {
        return repo.findByBrigadaId(idBrigada);
    }

    @Override
    public Voluntario findByDocumento(String documento) {
        return repo.findByDocumento(documento).orElse(null);
    }
}
