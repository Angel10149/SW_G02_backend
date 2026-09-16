package com.emergencia.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API - Sistema de Gestion de Emergencias El Nino Costero",
                version = "1.0.0",
                description = "API REST Curso Soluciones Web y Aplicaciones "
                        + "Distribuidas (SIST1402A). Monitoreo, alertas tempranas, puntos de ayuda, brigadas "
                        + "y reportes ciudadanos de incidentes.",
                contact = @Contact(name = "Proyecto UPN - SIST1402A - EXPOFEN 2026")
        ),
        security = @io.swagger.v3.oas.annotations.security.SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        description = "Pega aqui el token que devuelve /api/auth/login (sin la palabra 'Bearer', solo el token)"
)
public class OpenApiConfig {
}