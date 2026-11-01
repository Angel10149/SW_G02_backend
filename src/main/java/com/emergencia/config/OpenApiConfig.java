package com.emergencia.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI emergenciaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestión de Emergencias - El Niño Costero")
                        .description("Servicios REST para la gestión de emergencias relacionadas con el fenómeno del Niño Costero.")
                        .version("1.0.0"));
    }
}