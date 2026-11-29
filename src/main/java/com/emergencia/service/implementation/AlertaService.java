package com.emergencia.service.implementation;

import com.emergencia.exception.ModelNotFoundException;
import com.emergencia.model.Alerta;
import com.emergencia.model.LecturaMonitoreo;
import com.emergencia.model.Nivel;
import com.emergencia.model.ReporteIncidente;
import com.emergencia.model.Usuario;
import com.emergencia.repository.IAlertaRepository;
import com.emergencia.repository.IGenericRepository;
import com.emergencia.repository.ILecturaMonitoreoRepository;
import com.emergencia.repository.INivelRepository;
import com.emergencia.repository.IReporteIncidenteRepository;
import com.emergencia.repository.ITipoRiesgoRepository;
import com.emergencia.repository.IUsuarioRepository;
import com.emergencia.repository.IZonaRiesgoRepository;
import com.emergencia.service.IAlertaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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
    private final IReporteIncidenteRepository reporteRepo;
    private final HistorialReporteService historialService;
    private final ILecturaMonitoreoRepository lecturaRepo;

    @Override
    protected IGenericRepository<Alerta, Integer> getRepo() {
        return repo;
    }

    @Override
    @Transactional
    public Alerta save(Alerta obj) throws Exception {
        validarRelaciones(obj);
        ReporteIncidente reporte = resolverReporte(obj);
        resolverLectura(obj);
        // El emisor y la fecha los pone el servidor: no se pueden suplantar desde el cliente
        obj.setUsuario(usuarioActual());
        obj.setFechaEmision(LocalDateTime.now());
        Alerta guardada = super.save(obj);
        if (reporte != null) {
            anotarEnReporte(reporte, guardada, "Se emitió la alerta N.° ");
        }
        return guardada;
    }

    @Override
    @Transactional
    public Alerta update(Integer id, Alerta obj) throws Exception {
        validarRelaciones(obj);
        ReporteIncidente reporte = resolverReporte(obj);
        resolverLectura(obj);
        // Al editar se conservan el emisor y la fecha originales
        Alerta actual = findById(id);
        Integer idAnterior = actual.getReporteOrigen() != null ? actual.getReporteOrigen().getId() : null;
        obj.setUsuario(actual.getUsuario());
        obj.setFechaEmision(actual.getFechaEmision());
        Alerta guardada = super.update(id, obj);
        // Solo se anota si la alerta se vincula a un reporte distinto al que tenía
        if (reporte != null && !reporte.getId().equals(idAnterior)) {
            anotarEnReporte(reporte, guardada, "Se vinculó la alerta N.° ");
        }
        return guardada;
    }

    // Si la alerta indica un reporte de origen, debe existir (404). Devuelve el reporte completo o null.
    private ReporteIncidente resolverReporte(Alerta obj) {
        if (obj.getReporteOrigen() == null || obj.getReporteOrigen().getId() == null) {
            obj.setReporteOrigen(null);
            return null;
        }
        Integer idReporte = obj.getReporteOrigen().getId();
        ReporteIncidente reporte = reporteRepo.findById(idReporte)
                .orElseThrow(() -> new ModelNotFoundException("El reporte de incidente con id " + idReporte + " no existe"));
        obj.setReporteOrigen(reporte);
        return reporte;
    }

    // Si la alerta indica una lectura de origen, debe existir (404) y haber superado el umbral (400)
    private void resolverLectura(Alerta obj) {
        if (obj.getLecturaOrigen() == null || obj.getLecturaOrigen().getIdEstacion() == null) {
            obj.setLecturaOrigen(null);
            return;
        }
        Integer idLectura = obj.getLecturaOrigen().getIdEstacion();
        LecturaMonitoreo lectura = lecturaRepo.findById(idLectura)
                .orElseThrow(() -> new ModelNotFoundException("La lectura de monitoreo con id " + idLectura + " no existe"));
        if (!lectura.isExedeUmbral()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La lectura " + idLectura + " no supera el umbral");
        }
        obj.setLecturaOrigen(lectura);
    }

    // Deja constancia en el recorrido del reporte. Un reporte pendiente pasa a "En atención",
    // porque emitir una alerta a partir de él significa que Defensa Civil ya lo está atendiendo.
    private void anotarEnReporte(ReporteIncidente reporte, Alerta alerta, String prefijo) {
        if ("PENDIENTE".equals(reporte.getEstado())) {
            reporte.setEstado("EN_ATENCION");
            reporteRepo.save(reporte);
        }
        String nivel = nivelRepo.findById(alerta.getNivel().getIdNivel())
                .map(Nivel::getNombre)
                .orElse("");
        historialService.registrar(reporte, prefijo + alerta.getIdAlerta() + (nivel.isBlank() ? "" : " (nivel " + nivel + ")"));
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

    @Override
    public List<Alerta> findByReporteOrigen(Integer idReporte) {
        return repo.findByReporteOrigen_IdOrderByFechaEmisionDesc(idReporte);
    }

    // Antes de eliminar una lectura, sus alertas se conservan pero quedan sin lectura de origen
    @Override
    @Transactional
    public void desvincularLectura(Integer idLectura) {
        List<Alerta> alertas = repo.findByLecturaOrigen_IdEstacion(idLectura);
        alertas.forEach(a -> a.setLecturaOrigen(null));
        repo.saveAll(alertas);
    }

    // Antes de eliminar un reporte, sus alertas se conservan pero quedan sin reporte de origen
    @Override
    @Transactional
    public void desvincularReporte(Integer idReporte) {
        List<Alerta> alertas = repo.findByReporteOrigen_IdOrderByFechaEmisionDesc(idReporte);
        alertas.forEach(a -> a.setReporteOrigen(null));
        repo.saveAll(alertas);
    }
}
