package com.emergencia.config;

import com.emergencia.dto.UsuarioDTO;
import com.emergencia.model.Usuario;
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

        return mapper;
    }
}
