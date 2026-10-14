package com.emergencia.config;

import com.emergencia.dto.BrigadaDTO;
import com.emergencia.dto.UsuarioDTO;
import com.emergencia.dto.VoluntarioDTO;
import com.emergencia.model.Brigada;
import com.emergencia.model.Usuario;
import com.emergencia.model.Voluntario;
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
    public ModelMapper examMapper(){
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
}
