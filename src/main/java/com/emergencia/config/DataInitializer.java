package com.emergencia.config;

import com.emergencia.model.Rol;
import com.emergencia.model.TipoPuntoAyuda;
import com.emergencia.repository.IRolRepository;
import com.emergencia.repository.ITipoPuntoAyudaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final IRolRepository rolRepository;
    private final ITipoPuntoAyudaRepository tipoPuntoAyudaRepository;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            createRole(1, "ADMINISTRADOR", "Administrador",
                    "Gestiona usuarios, roles, permisos y la configuración general del sistema.");
            createRole(2, "OPERADOR_DEFENSA_CIVIL", "Operador de Defensa Civil",
                    "Revisa reportes, valida emergencias, gestiona alertas oficiales y coordina la atención de incidentes.");
            createRole(3, "BRIGADISTA", "Brigadista",
                    "Atiende emergencias asignadas, registra acciones realizadas y actualiza el estado de las intervenciones.");
            createRole(4, "CIUDADANO", "Ciudadano",
                    "Registra reportes de riesgos o emergencias y consulta alertas e información preventiva.");

            createTipoPuntoAyuda("ALBERGUE_TEMPORAL", "Albergue temporal",
                    "Espacio habilitado para alojar temporalmente a personas afectadas o evacuadas.");
            createTipoPuntoAyuda("CENTRO_SALUD", "Centro de salud",
                    "Establecimiento donde se brinda atención médica y primeros auxilios.");
            createTipoPuntoAyuda("PUNTO_DISTRIBUCION", "Punto de distribución",
                    "Lugar donde se entregan víveres, agua, medicamentos y otros suministros.");
            createTipoPuntoAyuda("PUNTO_EVACUACION", "Punto de evacuación",
                    "Lugar seguro donde se reúnen las personas evacuadas durante una emergencia.");
        };
    }

    private void createRole(Integer idRol, String codigo, String nombre, String descripcion) {
        if (rolRepository.findByCodigo(codigo).isEmpty()) {
            rolRepository.save(new Rol(idRol, codigo, nombre, descripcion));
        }
    }

    private void createTipoPuntoAyuda(String codigo, String nombre, String descripcion) {
        if (tipoPuntoAyudaRepository.findByCodigo(codigo).isEmpty()) {
            tipoPuntoAyudaRepository.save(new TipoPuntoAyuda(null, codigo, nombre, descripcion));
        }
    }
}
