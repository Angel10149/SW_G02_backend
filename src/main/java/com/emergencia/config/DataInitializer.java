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
            createRole("ADMINISTRADOR", "Administrador",
                    "Gestiona usuarios, roles, permisos y la configuración general del sistema.");
            createRole("OPERADOR_DEFENSA_CIVIL", "Operador de Defensa Civil",
                    "Revisa reportes, valida emergencias, gestiona alertas oficiales y coordina la atención de incidentes.");
            createRole("BRIGADISTA", "Brigadista",
                    "Atiende emergencias asignadas, registra acciones realizadas y actualiza el estado de las intervenciones.");
            createRole("CIUDADANO", "Ciudadano",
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

    private void createRole(String codigo, String nombre, String descripcion) {
        if (rolRepository.findByCodigo(codigo).isEmpty()) {
            rolRepository.save(new Rol(null, codigo, nombre, descripcion));
        }
    }

    private void createTipoPuntoAyuda(String codigo, String nombre, String descripcion) {
        if (tipoPuntoAyudaRepository.findByCodigo(codigo).isEmpty()) {
            tipoPuntoAyudaRepository.save(new TipoPuntoAyuda(null, codigo, nombre, descripcion));
        }
    }
}
