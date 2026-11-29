package com.emergencia.config;

import com.emergencia.dto.*;
import com.emergencia.model.*;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {
    @Bean
    public ModelMapper defaultMapper() {
        return new ModelMapper();
    }

    @Bean
    public ModelMapper UsuarioMapper(){
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT
        mapper.createTypeMap(UsuarioDTO.class, Usuario.class)
                .addMapping(UsuarioDTO::getIdUsuario, Usuario::setIdUsuario)
                .addMapping(UsuarioDTO::getUserName, Usuario::setUserName)
                .addMapping(UsuarioDTO::getPassword, Usuario::setPassword)
                .addMapping(UsuarioDTO::getRol, Usuario::setRol)
                .addMapping(UsuarioDTO::getNombre, Usuario::setNombre)
                .addMapping(UsuarioDTO::getApellido, Usuario::setApellido)
                .addMapping(UsuarioDTO::getEnabled, Usuario::setEnabled);

        // LECTURA GET
        mapper.createTypeMap(Usuario.class, UsuarioDTO.class)
                .addMapping(Usuario::getIdUsuario, UsuarioDTO::setIdUsuario)
                .addMapping(Usuario::getUserName, UsuarioDTO::setUserName)
                .addMapping(Usuario::getPassword, UsuarioDTO::setPassword)
                .addMapping(Usuario::getRol, UsuarioDTO::setRol)
                .addMapping(Usuario::getNombre, UsuarioDTO::setNombre)
                .addMapping(Usuario::getApellido, UsuarioDTO::setApellido)
                .addMapping(Usuario::getEnabled, UsuarioDTO::setEnabled);
        return mapper;
    }
    @Bean
    public ModelMapper BrigadaMapper(){
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - Brigada
        mapper.createTypeMap(BrigadaDTO.class, Brigada.class)
                .addMapping(BrigadaDTO::getId, Brigada::setId)
                .addMapping(BrigadaDTO::getNombre, Brigada::setNombre)
                .addMapping(BrigadaDTO::getTipo, Brigada::setTipo)
                .addMapping(BrigadaDTO::getZona, Brigada::setZona);

        // LECTURA GET - Brigada
        mapper.createTypeMap(Brigada.class, BrigadaDTO.class)
                .addMapping(Brigada::getId, BrigadaDTO::setId)
                .addMapping(Brigada::getNombre, BrigadaDTO::setNombre)
                .addMapping(Brigada::getTipo, BrigadaDTO::setTipo)
                .addMapping(Brigada::getZona, BrigadaDTO::setZona);
        return mapper;
    }
    @Bean
    public ModelMapper VoluntarioMapper(){
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - Voluntario
        mapper.createTypeMap(VoluntarioDTO.class, Voluntario.class)
                .addMapping(VoluntarioDTO::getId, Voluntario::setId)
                .addMapping(VoluntarioDTO::getNombre, Voluntario::setNombre)
                .addMapping(VoluntarioDTO::getApellido, Voluntario::setApellido)
                .addMapping(VoluntarioDTO::getDocumento, Voluntario::setDocumento)
                .addMapping(VoluntarioDTO::getTelefono, Voluntario::setTelefono)
                .addMapping(VoluntarioDTO::getEspecialidad, Voluntario::setEspecialidad)
                .addMapping(VoluntarioDTO::getUbicacion, Voluntario::setUbicacion)
                .addMapping(VoluntarioDTO::getMayorEdad, Voluntario::setMayorEdad)
                .addMapping(VoluntarioDTO::getBrigada, Voluntario::setBrigada)
                .addMapping(VoluntarioDTO::getEstadoPostulacion, Voluntario::setEstadoPostulacion)
                .addMapping(VoluntarioDTO::getEvaluadoPor, Voluntario::setEvaluadoPor)
                .addMapping(VoluntarioDTO::getFechaEvaluacion, Voluntario::setFechaEvaluacion)
                .addMapping(VoluntarioDTO::getObservacionEvaluacion, Voluntario::setObservacionEvaluacion);

        // LECTURA GET - Voluntario
        mapper.createTypeMap(Voluntario.class, VoluntarioDTO.class)
                .addMapping(Voluntario::getId, VoluntarioDTO::setId)
                .addMapping(Voluntario::getNombre, VoluntarioDTO::setNombre)
                .addMapping(Voluntario::getApellido, VoluntarioDTO::setApellido)
                .addMapping(Voluntario::getDocumento, VoluntarioDTO::setDocumento)
                .addMapping(Voluntario::getTelefono, VoluntarioDTO::setTelefono)
                .addMapping(Voluntario::getEspecialidad, VoluntarioDTO::setEspecialidad)
                .addMapping(Voluntario::getUbicacion, VoluntarioDTO::setUbicacion)
                .addMapping(Voluntario::getMayorEdad, VoluntarioDTO::setMayorEdad)
                .addMapping(Voluntario::getBrigada, VoluntarioDTO::setBrigada)
                .addMapping(Voluntario::getEstadoPostulacion, VoluntarioDTO::setEstadoPostulacion)
                .addMapping(Voluntario::getEvaluadoPor, VoluntarioDTO::setEvaluadoPor)
                .addMapping(Voluntario::getFechaEvaluacion, VoluntarioDTO::setFechaEvaluacion)
                .addMapping(Voluntario::getObservacionEvaluacion, VoluntarioDTO::setObservacionEvaluacion);

        return mapper;
    }
    @Bean
    public ModelMapper ReporteIncidenteMapper(){
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - ReporteIncidente
        mapper.createTypeMap(ReporteIncidenteDTO.class, ReporteIncidente.class)
                .addMapping(ReporteIncidenteDTO::getId, ReporteIncidente::setId)
                .addMapping(ReporteIncidenteDTO::getZona, ReporteIncidente::setZona)
                .addMapping(ReporteIncidenteDTO::getNombreCiudadano, ReporteIncidente::setNombreCiudadano)
                .addMapping(ReporteIncidenteDTO::getApellidoCiudadano, ReporteIncidente::setApellidoCiudadano)
                .addMapping(ReporteIncidenteDTO::getDocumentoCiudadano, ReporteIncidente::setDocumentoCiudadano)
                .addMapping(ReporteIncidenteDTO::getTelefonoCiudadano, ReporteIncidente::setTelefonoCiudadano)
                .addMapping(ReporteIncidenteDTO::getDescripcion, ReporteIncidente::setDescripcion)
                .addMapping(ReporteIncidenteDTO::getFecha, ReporteIncidente::setFecha)
                .addMapping(ReporteIncidenteDTO::getEstado, ReporteIncidente::setEstado)
                .addMapping(ReporteIncidenteDTO::getBrigada, ReporteIncidente::setBrigada)
                .addMapping(ReporteIncidenteDTO::getPuntoAyuda, ReporteIncidente::setPuntoAyuda);

        // LECTURA GET - ReporteIncidente
        mapper.createTypeMap(ReporteIncidente.class, ReporteIncidenteDTO.class)
                .addMapping(ReporteIncidente::getId, ReporteIncidenteDTO::setId)
                .addMapping(ReporteIncidente::getZona, ReporteIncidenteDTO::setZona)
                .addMapping(ReporteIncidente::getNombreCiudadano, ReporteIncidenteDTO::setNombreCiudadano)
                .addMapping(ReporteIncidente::getApellidoCiudadano, ReporteIncidenteDTO::setApellidoCiudadano)
                .addMapping(ReporteIncidente::getDocumentoCiudadano, ReporteIncidenteDTO::setDocumentoCiudadano)
                .addMapping(ReporteIncidente::getTelefonoCiudadano, ReporteIncidenteDTO::setTelefonoCiudadano)
                .addMapping(ReporteIncidente::getDescripcion, ReporteIncidenteDTO::setDescripcion)
                .addMapping(ReporteIncidente::getFecha, ReporteIncidenteDTO::setFecha)
                .addMapping(ReporteIncidente::getEstado, ReporteIncidenteDTO::setEstado)
                .addMapping(ReporteIncidente::getBrigada, ReporteIncidenteDTO::setBrigada)
                .addMapping(ReporteIncidente::getPuntoAyuda, ReporteIncidenteDTO::setPuntoAyuda);

        return mapper;
    }
    @Bean
    public ModelMapper TipoRiesgoMapper(){
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - TipoRiesgo
        mapper.createTypeMap(TipoRiesgoDTO.class, TipoRiesgo.class)
                .addMapping(TipoRiesgoDTO::getId, TipoRiesgo::setId)
                .addMapping(TipoRiesgoDTO::getNombre, TipoRiesgo::setNombre)
                .addMapping(TipoRiesgoDTO::getDescripcion, TipoRiesgo::setDescripcion);

        // LECTURA GET - TipoRiesgo
        mapper.createTypeMap(TipoRiesgo.class, TipoRiesgoDTO.class)
                .addMapping(TipoRiesgo::getId, TipoRiesgoDTO::setId)
                .addMapping(TipoRiesgo::getNombre, TipoRiesgoDTO::setNombre)
                .addMapping(TipoRiesgo::getDescripcion, TipoRiesgoDTO::setDescripcion);
        return mapper;
    }

    @Bean
    public ModelMapper AlertaMapper() {
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - Alerta
        mapper.createTypeMap(AlertaDTO.class, Alerta.class)
                .addMapping(AlertaDTO::getIdAlerta, Alerta::setIdAlerta)
                .addMapping(AlertaDTO::getZonaRiesgo, Alerta::setZonaRiesgo)
                .addMapping(AlertaDTO::getTipoRiesgo, Alerta::setTipoRiesgo)
                .addMapping(AlertaDTO::getUsuario, Alerta::setUsuario)
                .addMapping(AlertaDTO::getNivel, Alerta::setNivel)
                .addMapping(AlertaDTO::getDescripcion, Alerta::setDescripcion)
                .addMapping(AlertaDTO::getFechaEmision, Alerta::setFechaEmision)
                .addMapping(AlertaDTO::isEnabled, Alerta::setEnabled)
                .addMapping(AlertaDTO::getReporteOrigen, Alerta::setReporteOrigen)
                .addMapping(AlertaDTO::getLecturaOrigen, Alerta::setLecturaOrigen);

        // LECTURA GET - Alerta
        mapper.createTypeMap(Alerta.class, AlertaDTO.class)
                .addMapping(Alerta::getIdAlerta, AlertaDTO::setIdAlerta)
                .addMapping(Alerta::getZonaRiesgo, AlertaDTO::setZonaRiesgo)
                .addMapping(Alerta::getTipoRiesgo, AlertaDTO::setTipoRiesgo)
                .addMapping(Alerta::getUsuario, AlertaDTO::setUsuario)
                .addMapping(Alerta::getNivel, AlertaDTO::setNivel)
                .addMapping(Alerta::getDescripcion, AlertaDTO::setDescripcion)
                .addMapping(Alerta::getFechaEmision, AlertaDTO::setFechaEmision)
                .addMapping(Alerta::isEnabled, AlertaDTO::setEnabled)
                .addMapping(Alerta::getReporteOrigen, AlertaDTO::setReporteOrigen)
                .addMapping(Alerta::getLecturaOrigen, AlertaDTO::setLecturaOrigen);

        return mapper;
    }

    @Bean
    public ModelMapper RecursoAyudaMapper() {
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - RecursoAyuda
        mapper.createTypeMap(RecursoAyudaDTO.class, RecursoAyuda.class)
                .addMapping(RecursoAyudaDTO::getIdRecursoAyuda, RecursoAyuda::setIdRecursoAyuda)
                .addMapping(RecursoAyudaDTO::getPuntoAyuda, RecursoAyuda::setPuntoAyuda)
                .addMapping(RecursoAyudaDTO::getNombre, RecursoAyuda::setNombre)
                .addMapping(RecursoAyudaDTO::getCantidad, RecursoAyuda::setCantidad)
                .addMapping(RecursoAyudaDTO::getUnidadMedida, RecursoAyuda::setUnidadMedida);

        // LECTURA GET - RecursoAyuda
        mapper.createTypeMap(RecursoAyuda.class, RecursoAyudaDTO.class)
                .addMapping(RecursoAyuda::getIdRecursoAyuda, RecursoAyudaDTO::setIdRecursoAyuda)
                .addMapping(RecursoAyuda::getPuntoAyuda, RecursoAyudaDTO::setPuntoAyuda)
                .addMapping(RecursoAyuda::getNombre, RecursoAyudaDTO::setNombre)
                .addMapping(RecursoAyuda::getCantidad, RecursoAyudaDTO::setCantidad)
                .addMapping(RecursoAyuda::getUnidadMedida, RecursoAyudaDTO::setUnidadMedida);

        return mapper;
    }

    @Bean
    public ModelMapper ZonaRiesgoMapper() {
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - ZonaRiesgo
        mapper.createTypeMap(ZonaRiesgoDTO.class, ZonaRiesgo.class)
                .addMapping(ZonaRiesgoDTO::getIdZona, ZonaRiesgo::setIdZona)
                .addMapping(ZonaRiesgoDTO::getNombre, ZonaRiesgo::setNombre)
                .addMapping(ZonaRiesgoDTO::getDistrito, ZonaRiesgo::setDistrito)
                .addMapping(ZonaRiesgoDTO::getNivelRiesgo, ZonaRiesgo::setNivelRiesgo)
                .addMapping(ZonaRiesgoDTO::getPoblacionEstimada, ZonaRiesgo::setPoblacionEstimada)
                .addMapping(ZonaRiesgoDTO::getLatitud, ZonaRiesgo::setLatitud)
                .addMapping(ZonaRiesgoDTO::getLongitud, ZonaRiesgo::setLongitud);

        // LECTURA GET - ZonaRiesgo
        mapper.createTypeMap(ZonaRiesgo.class, ZonaRiesgoDTO.class)
                .addMapping(ZonaRiesgo::getIdZona, ZonaRiesgoDTO::setIdZona)
                .addMapping(ZonaRiesgo::getNombre, ZonaRiesgoDTO::setNombre)
                .addMapping(ZonaRiesgo::getDistrito, ZonaRiesgoDTO::setDistrito)
                .addMapping(ZonaRiesgo::getNivelRiesgo, ZonaRiesgoDTO::setNivelRiesgo)
                .addMapping(ZonaRiesgo::getPoblacionEstimada, ZonaRiesgoDTO::setPoblacionEstimada)
                .addMapping(ZonaRiesgo::getLatitud, ZonaRiesgoDTO::setLatitud)
                .addMapping(ZonaRiesgo::getLongitud, ZonaRiesgoDTO::setLongitud);

        return mapper;
    }

    @Bean
    public ModelMapper EstacionMonitoreoMapper() {
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - EstacionMonitoreo
        mapper.createTypeMap(EstacionMonitoreoDTO.class, EstacionMonitoreo.class)
                .addMapping(EstacionMonitoreoDTO::getIdEstacionMonitoreo, EstacionMonitoreo::setIdEstacionMonitoreo)
                .addMapping(EstacionMonitoreoDTO::getNombre, EstacionMonitoreo::setNombre)
                .addMapping(EstacionMonitoreoDTO::getTipo, EstacionMonitoreo::setTipo)
                .addMapping(EstacionMonitoreoDTO::getZonaRiesgo, EstacionMonitoreo::setZonaRiesgo);

        // LECTURA GET - EstacionMonitoreo
        mapper.createTypeMap(EstacionMonitoreo.class, EstacionMonitoreoDTO.class)
                .addMapping(EstacionMonitoreo::getIdEstacionMonitoreo, EstacionMonitoreoDTO::setIdEstacionMonitoreo)
                .addMapping(EstacionMonitoreo::getNombre, EstacionMonitoreoDTO::setNombre)
                .addMapping(EstacionMonitoreo::getTipo, EstacionMonitoreoDTO::setTipo)
                .addMapping(EstacionMonitoreo::getZonaRiesgo, EstacionMonitoreoDTO::setZonaRiesgo);

        return mapper;
    }

    @Bean
    public ModelMapper LecturaMonitoreoMapper() {
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - LecturaMonitoreo
        mapper.createTypeMap(LecturaMonitoreoDTO.class, LecturaMonitoreo.class)
                .addMapping(LecturaMonitoreoDTO::getIdEstacion, LecturaMonitoreo::setIdEstacion)
                .addMapping(LecturaMonitoreoDTO::getEstacionMonitoreo, LecturaMonitoreo::setEstacionMonitoreo)
                .addMapping(LecturaMonitoreoDTO::getValor, LecturaMonitoreo::setValor)
                .addMapping(LecturaMonitoreoDTO::getUnidadMedida, LecturaMonitoreo::setUnidadMedida)
                .addMapping(LecturaMonitoreoDTO::getFecha, LecturaMonitoreo::setFecha)
                .addMapping(LecturaMonitoreoDTO::isExedeUmbral, LecturaMonitoreo::setExedeUmbral);

        // LECTURA GET - LecturaMonitoreo
        mapper.createTypeMap(LecturaMonitoreo.class, LecturaMonitoreoDTO.class)
                .addMapping(LecturaMonitoreo::getIdEstacion, LecturaMonitoreoDTO::setIdEstacion)
                .addMapping(LecturaMonitoreo::getEstacionMonitoreo, LecturaMonitoreoDTO::setEstacionMonitoreo)
                .addMapping(LecturaMonitoreo::getValor, LecturaMonitoreoDTO::setValor)
                .addMapping(LecturaMonitoreo::getUnidadMedida, LecturaMonitoreoDTO::setUnidadMedida)
                .addMapping(LecturaMonitoreo::getFecha, LecturaMonitoreoDTO::setFecha)
                .addMapping(LecturaMonitoreo::isExedeUmbral, LecturaMonitoreoDTO::setExedeUmbral);

        return mapper;
    }

    @Bean
    public ModelMapper PuntoAyudaMapper() {
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - PuntoAyuda
        mapper.createTypeMap(PuntoAyudaDTO.class, PuntoAyuda.class)
                .addMapping(PuntoAyudaDTO::getIdPuntoAyuda, PuntoAyuda::setIdPuntoAyuda)
                .addMapping(PuntoAyudaDTO::getNombre, PuntoAyuda::setNombre)
                .addMapping(PuntoAyudaDTO::getTipoPuntoAyuda, PuntoAyuda::setTipoPuntoAyuda)
                .addMapping(PuntoAyudaDTO::getDireccion, PuntoAyuda::setDireccion)
                .addMapping(PuntoAyudaDTO::getCapacidad, PuntoAyuda::setCapacidad)
                .addMapping(PuntoAyudaDTO::getZonaRiesgo, PuntoAyuda::setZonaRiesgo);

        // LECTURA GET - PuntoAyuda
        mapper.createTypeMap(PuntoAyuda.class, PuntoAyudaDTO.class)
                .addMapping(PuntoAyuda::getIdPuntoAyuda, PuntoAyudaDTO::setIdPuntoAyuda)
                .addMapping(PuntoAyuda::getNombre, PuntoAyudaDTO::setNombre)
                .addMapping(PuntoAyuda::getTipoPuntoAyuda, PuntoAyudaDTO::setTipoPuntoAyuda)
                .addMapping(PuntoAyuda::getDireccion, PuntoAyudaDTO::setDireccion)
                .addMapping(PuntoAyuda::getCapacidad, PuntoAyudaDTO::setCapacidad)
                .addMapping(PuntoAyuda::getZonaRiesgo, PuntoAyudaDTO::setZonaRiesgo);

        return mapper;
    }
}
