package com.emergencia.config;

import com.emergencia.model.Nivel;
import com.emergencia.model.NivelRiesgo;
import com.emergencia.model.Rol;
import com.emergencia.model.Tipo;
import com.emergencia.model.TipoPuntoAyuda;
import com.emergencia.model.Usuario;
import com.emergencia.repository.INivelRepository;
import com.emergencia.repository.INivelRiesgoRepository;
import com.emergencia.repository.IRolRepository;
import com.emergencia.repository.IUsuarioRepository;
import com.emergencia.repository.ITipoPuntoAyudaRepository;
import com.emergencia.repository.ITipoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final IRolRepository rolRepository;
    private final ITipoPuntoAyudaRepository tipoPuntoAyudaRepository;
    private final INivelRepository nivelRepository;
    private final INivelRiesgoRepository nivelRiesgoRepository;
    private final ITipoRepository tipoRepository;
    private final IUsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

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

            createUsuario("admin", "admin123", "ADMINISTRADOR", "Administrador", "Sistema");
            createUsuario("operador", "operador123", "OPERADOR_DEFENSA_CIVIL", "Operador", "Defensa Civil");

            createTipoPuntoAyuda("ALBERGUE_TEMPORAL", "Albergue temporal",
                    "Espacio habilitado para alojar temporalmente a personas afectadas o evacuadas.");
            createTipoPuntoAyuda("CENTRO_SALUD", "Centro de salud",
                    "Establecimiento donde se brinda atención médica y primeros auxilios.");
            createTipoPuntoAyuda("PUNTO_DISTRIBUCION", "Punto de distribución",
                    "Lugar donde se entregan víveres, agua, medicamentos y otros suministros.");
            createTipoPuntoAyuda("PUNTO_EVACUACION", "Punto de evacuación",
                    "Lugar seguro donde se reúnen las personas evacuadas durante una emergencia.");

            createNivel("Verde", "Vigilancia",
                    "Monitoreo preventivo; no se identifican condiciones de peligro inminente.");
            createNivel("Amarillo", "Prealerta",
                    "Hay condiciones que requieren atención y preparación de la población.");
            createNivel("Naranja", "Alerta",
                    "Existe riesgo alto; se deben activar medidas preventivas y coordinar recursos.");
            createNivel("Rojo", "Emergencia",
                    "Peligro inminente o evento en curso; se requiere respuesta inmediata.");

            createNivelRiesgo("BAJO", "Bajo",
                    "Zona con baja susceptibilidad a inundaciones o movimientos en masa.");
            createNivelRiesgo("MEDIO", "Medio",
                    "Zona con susceptibilidad moderada ante lluvias intensas; requiere vigilancia preventiva.");
            createNivelRiesgo("ALTO", "Alto",
                    "Zona altamente expuesta a inundaciones, huaicos o desbordes de ríos durante El Niño Costero.");
            createNivelRiesgo("MUY_ALTO", "Muy alto",
                    "Zona crítica con peligro inminente de afectación severa a la población e infraestructura.");

            createTipoEstacion("PLUVIOMETRICA", "Pluviométrica",
                    "Estación destinada a medir la cantidad e intensidad de las precipitaciones (lluvias).");
            createTipoEstacion("HIDROMETRICA", "Hidrométrica",
                    "Estación ubicada en ríos o quebradas para monitorear el nivel y caudal del agua.");
            createTipoEstacion("METEOROLOGICA", "Meteorológica",
                    "Estación que registra variables climáticas como temperatura, humedad y velocidad del viento.");
            createTipoEstacion("HIDROLOGICA", "Hidrológica",
                    "Estación de monitoreo integral del comportamiento de cuencas y cuerpos de agua.");
        };
    }

    private void createRole(String codigo, String nombre, String descripcion) {
        if (rolRepository.findByCodigo(codigo).isEmpty()) {
            rolRepository.save(new Rol(null, codigo, nombre, descripcion));
        }
    }

    private void createUsuario(String userName, String password, String codigoRol, String nombre, String apellido) {
        if (usuarioRepository.findByUserName(userName).isEmpty()) {
            Rol rol = rolRepository.findByCodigo(codigoRol).orElseThrow();
            usuarioRepository.save(new Usuario(null, userName, passwordEncoder.encode(password),
                    rol, nombre, apellido, true));
        }
    }

    private void createTipoPuntoAyuda(String codigo, String nombre, String descripcion) {
        if (tipoPuntoAyudaRepository.findByCodigo(codigo).isEmpty()) {
            tipoPuntoAyudaRepository.save(new TipoPuntoAyuda(null, codigo, nombre, descripcion));
        }
    }

    private void createNivel(String codigo, String nombre, String descripcion) {
        Nivel nivel = nivelRepository.findByCodigo(codigo)
                .orElseGet(() -> new Nivel(null, codigo, nombre, descripcion));
        nivel.setNombre(nombre);
        nivel.setDescripcion(descripcion);
        nivelRepository.save(nivel);
    }

    private void createNivelRiesgo(String codigo, String nombre, String descripcion) {
        NivelRiesgo nivelRiesgo = nivelRiesgoRepository.findByCodigo(codigo)
                .orElseGet(() -> new NivelRiesgo(null, codigo, nombre, descripcion));
        nivelRiesgo.setNombre(nombre);
        nivelRiesgo.setDescripcion(descripcion);
        nivelRiesgoRepository.save(nivelRiesgo);
    }

    private void createTipoEstacion(String codigo, String nombre, String descripcion) {
        Tipo tipo = tipoRepository.findByCodigo(codigo)
                .orElseGet(() -> new Tipo(null, codigo, nombre, descripcion));
        tipo.setNombre(nombre);
        tipo.setDescripcion(descripcion);
        tipoRepository.save(tipo);
    }
}
