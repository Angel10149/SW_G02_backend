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
                .addMapping(UsuarioDTO::getUserName, Usuario::setUserName)
                .addMapping(UsuarioDTO::getPassword, Usuario::setPassword)
                .addMapping(UsuarioDTO::getRol, Usuario::setRol)
                .addMapping(UsuarioDTO::getNombre, Usuario::setNombre)
                .addMapping(UsuarioDTO::getApellido, Usuario::setApellido)
                .addMapping(UsuarioDTO::getEnabled, Usuario::setEnabled);

        // LECTURA GET
        mapper.createTypeMap(Usuario.class, UsuarioDTO.class)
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
                .addMapping(BrigadaDTO::getNombre, Brigada::setNombre)
                .addMapping(BrigadaDTO::getTipo, Brigada::setTipo)
                .addMapping(BrigadaDTO::getZona, Brigada::setZona);

        // LECTURA GET - Brigada
        mapper.createTypeMap(Brigada.class, BrigadaDTO.class)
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
                .addMapping(VoluntarioDTO::getNombre, Voluntario::setNombre)
                .addMapping(VoluntarioDTO::getApellido, Voluntario::setApellido)
                .addMapping(VoluntarioDTO::getDocumento, Voluntario::setDocumento)
                .addMapping(VoluntarioDTO::getTelefono, Voluntario::setTelefono)
                .addMapping(VoluntarioDTO::getBrigada, Voluntario::setBrigada);

        // LECTURA GET - Voluntario
        mapper.createTypeMap(Voluntario.class, VoluntarioDTO.class)
                .addMapping(Voluntario::getNombre, VoluntarioDTO::setNombre)
                .addMapping(Voluntario::getApellido, VoluntarioDTO::setApellido)
                .addMapping(Voluntario::getDocumento, VoluntarioDTO::setDocumento)
                .addMapping(Voluntario::getTelefono, VoluntarioDTO::setTelefono)
                .addMapping(Voluntario::getBrigada, VoluntarioDTO::setBrigada);

        return mapper;
    }
    @Bean
    public ModelMapper ReporteIncidenteMapper(){
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - ReporteIncidente
        mapper.createTypeMap(ReporteIncidenteDTO.class, ReporteIncidente.class)
                .addMapping(ReporteIncidenteDTO::getZona, ReporteIncidente::setZona)
                .addMapping(ReporteIncidenteDTO::getNombreCiudadano, ReporteIncidente::setNombreCiudadano)
                .addMapping(ReporteIncidenteDTO::getApellidoCiudadano, ReporteIncidente::setApellidoCiudadano)
                .addMapping(ReporteIncidenteDTO::getDocumentoCiudadano, ReporteIncidente::setDocumentoCiudadano)
                .addMapping(ReporteIncidenteDTO::getTelefonoCiudadano, ReporteIncidente::setTelefonoCiudadano)
                .addMapping(ReporteIncidenteDTO::getDescripcion, ReporteIncidente::setDescripcion)
                .addMapping(ReporteIncidenteDTO::getFecha, ReporteIncidente::setFecha)
                .addMapping(ReporteIncidenteDTO::getEstado, ReporteIncidente::setEstado);

        // LECTURA GET - ReporteIncidente
        mapper.createTypeMap(ReporteIncidente.class, ReporteIncidenteDTO.class)
                .addMapping(ReporteIncidente::getZona, ReporteIncidenteDTO::setZona)
                .addMapping(ReporteIncidente::getNombreCiudadano, ReporteIncidenteDTO::setNombreCiudadano)
                .addMapping(ReporteIncidente::getApellidoCiudadano, ReporteIncidenteDTO::setApellidoCiudadano)
                .addMapping(ReporteIncidente::getDocumentoCiudadano, ReporteIncidenteDTO::setDocumentoCiudadano)
                .addMapping(ReporteIncidente::getTelefonoCiudadano, ReporteIncidenteDTO::setTelefonoCiudadano)
                .addMapping(ReporteIncidente::getDescripcion, ReporteIncidenteDTO::setDescripcion)
                .addMapping(ReporteIncidente::getFecha, ReporteIncidenteDTO::setFecha)
                .addMapping(ReporteIncidente::getEstado, ReporteIncidenteDTO::setEstado);

        return mapper;
    }
    @Bean
    public ModelMapper TipoRiesgoMapper(){
        ModelMapper mapper = new ModelMapper();

        // ESCRITURA POST PUT - TipoRiesgo
        mapper.createTypeMap(TipoRiesgoDTO.class, TipoRiesgo.class)
                .addMapping(TipoRiesgoDTO::getNombre, TipoRiesgo::setNombre)
                .addMapping(TipoRiesgoDTO::getDescripcion, TipoRiesgo::setDescripcion);

        // LECTURA GET - TipoRiesgo
        mapper.createTypeMap(TipoRiesgo.class, TipoRiesgoDTO.class)
                .addMapping(TipoRiesgo::getNombre, TipoRiesgoDTO::setNombre)
                .addMapping(TipoRiesgo::getDescripcion, TipoRiesgoDTO::setDescripcion);
        return mapper;
    }
}
