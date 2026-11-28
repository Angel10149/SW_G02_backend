package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.Alerta;
import com.emergencia.model.Usuario;
import com.emergencia.repository.IAlertaRepository;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.INivelRepository;
import com.emergencia.repository.ITipoRiesgoRepository;
import com.emergencia.repository.IUsuarioRepository;
import com.emergencia.repository.IZonaRiesgoRepository;
import com.emergencia.service.IAlertaService;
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
public class AlertaService extends GenericService<Alerta, Integer> implements IAlertaService {
    private final IAlertaRepository repo;
    private final IZonaRiesgoRepository zonaRepo;
    private final ITipoRiesgoRepository tipoRiesgoRepo;
    private final INivelRepository nivelRepo;
    private final IUsuarioRepository usuarioRepo;

    @Override
    protected IGenericRepository<Alerta, Integer> getRepo() {
        return repo;
    }

    @Override
    public Alerta save(Alerta obj) throws Exception {
        validarRelaciones(obj);
        // El emisor y la fecha los pone el servidor: no se pueden suplantar desde el cliente
        obj.setUsuario(usuarioActual());
        obj.setFechaEmision(LocalDateTime.now());
        return super.save(obj);
    }

    @Override
    public Alerta update(Integer id, Alerta obj) throws Exception {
        validarRelaciones(obj);
        // Al editar se conservan el emisor y la fecha originales
        Alerta actual = findById(id);
        obj.setUsuario(actual.getUsuario());
        obj.setFechaEmision(actual.getFechaEmision());
        return super.update(id, obj);
    }

    // Las relaciones deben existir; si no, 404 con un mensaje claro (antes la BD respondía 409 genérico)
    private void validarRelaciones(Alerta obj) {
        Integer idZona = obj.getZonaRiesgo() != null ? obj.getZonaRiesgo().getIdZona() : null;
        if (idZona == null || !zonaRepo.existsById(idZona)) {
            throw new ModelNotFoundException("La zona de riesgo con id " + idZona + " no existe");
        }
        Integer idTipo = obj.getTipoRiesgo() != null ? obj.getTipoRiesgo().getId() : null;
        if (idTipo == null || !tipoRiesgoRepo.existsById(idTipo)) {
            throw new ModelNotFoundException("El tipo de riesgo con id " + idTipo + " no existe");
        }
        Integer idNivel = obj.getNivel() != null ? obj.getNivel().getIdNivel() : null;
        if (idNivel == null || !nivelRepo.existsById(idNivel)) {
            throw new ModelNotFoundException("El nivel de alerta con id " + idNivel + " no existe");
        }
    }

    // Usuario que inició sesión (viene del token JWT validado por JwtRequestFilter)
    private Usuario usuarioActual() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userName = auth != null ? auth.getName() : null;
        return usuarioRepo.findByUserName(userName)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "No se pudo identificar al usuario emisor"));
    }

    @Override
    public List<Alerta> findByEnabledTrue() {
        return repo.findByEnabledTrueOrderByFechaEmisionDesc();
    }

    @Override
    public List<Alerta> findByZonaRiesgo(Integer idZona) {
        return repo.findByZonaRiesgo_IdZona(idZona);
    }
}
