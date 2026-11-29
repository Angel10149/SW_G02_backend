package com.emergencia.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

//Clase S7
@Configuration
@EnableWebSecurity
@EnableMethodSecurity //Para usar @PreAuthorize en los controladores/service
@RequiredArgsConstructor
public class WebSecurityConfig {

    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final UserDetailsService jwtUserDetailsService;
    private final JwtRequestFilter jwtRequestFilter;

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public static PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(jwtUserDetailsService).passwordEncoder(passwordEncoder());
    }

    // Catálogos que se preparan antes de la emergencia
    private static final String[] RUTAS_CONFIGURACION = {
            "/v1/zonaRiesgo", "/v1/zonaRiesgo/**",
            "/v1/tipoRiesgo", "/v1/tipoRiesgo/**",
            "/v1/estacionMonitoreo", "/v1/estacionMonitoreo/**",
            "/v1/brigada", "/v1/brigada/**",
            "/v1/puntoAyuda", "/v1/puntoAyuda/**"
    };

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        //Desde Spring Boot 3.1+
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(req -> req
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/error").permitAll()
                        .requestMatchers("/login", "/v1/auth/**", "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        // Público solo lo vigente: las alertas deshabilitadas y el listado completo requieren sesión
                        .requestMatchers(HttpMethod.GET, "/v1/alerta/vigentes").permitAll()
                        .requestMatchers(HttpMethod.GET, "/v1/zonaRiesgo", "/v1/zonaRiesgo/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/v1/puntoAyuda", "/v1/puntoAyuda/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/v1/reporteIncidente").permitAll()
                        .requestMatchers(HttpMethod.GET, "/v1/reporteIncidente/seguimiento/*").permitAll()
                        .requestMatchers(HttpMethod.POST, "/v1/voluntario/postular").permitAll()
                        .requestMatchers(HttpMethod.GET, "/v1/voluntario/seguimiento/*").permitAll()
                        .requestMatchers("/v1/usuario/**").hasRole("ADMINISTRADOR")
                        .requestMatchers("/v1/auditoria/**").hasRole("ADMINISTRADOR")
                        // Configuración previa a la emergencia: solo el administrador la crea o cambia.
                        // El operador puede leerla (GET) porque la usa en las listas desplegables.
                        .requestMatchers(HttpMethod.POST, RUTAS_CONFIGURACION).hasRole("ADMINISTRADOR")
                        .requestMatchers(HttpMethod.PUT, RUTAS_CONFIGURACION).hasRole("ADMINISTRADOR")
                        .requestMatchers(HttpMethod.DELETE, RUTAS_CONFIGURACION).hasRole("ADMINISTRADOR")
                        // Los datos de los voluntarios y su evaluación solo los maneja el administrador
                        .requestMatchers("/v1/voluntario", "/v1/voluntario/**").hasRole("ADMINISTRADOR")
                        .anyRequest().hasAnyRole("ADMINISTRADOR", "OPERADOR_DEFENSA_CIVIL")
                )
                .exceptionHandling(e -> e.authenticationEntryPoint(jwtAuthenticationEntryPoint))
                .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}
