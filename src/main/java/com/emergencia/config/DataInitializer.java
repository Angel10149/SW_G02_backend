package com.emergencia.config;

import com.emergencia.model.Rol;
import com.emergencia.repository.IRolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final IRolRepository rolRepository;

    @Bean
    public CommandLineRunner initRoles() {
        return args -> {
            createRole(1, "ADMINISTRADOR", "Administrador",
                    "Gestiona usuarios, roles, permisos y la configuración general del sistema.");
            createRole(2, "OPERADOR_DEFENSA_CIVIL", "Operador de Defensa Civil",
                    "Revisa reportes, valida emergencias, gestiona alertas oficiales y coordina la atención de incidentes.");
            createRole(3, "BRIGADISTA", "Brigadista",
                    "Atiende emergencias asignadas, registra acciones realizadas y actualiza el estado de las intervenciones.");
            createRole(4, "CIUDADANO", "Ciudadano",
                    "Registra reportes de riesgos o emergencias y consulta alertas e información preventiva.");
        };
    }

    private void createRole(Integer idRol, String codigo, String nombre, String descripcion) {
        if (rolRepository.findByCodigo(codigo).isEmpty()) {
            rolRepository.save(new Rol(idRol, codigo, nombre, descripcion));
        }
    }
}
