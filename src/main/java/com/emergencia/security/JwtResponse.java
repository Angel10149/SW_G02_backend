package com.emergencia.security;

import com.fasterxml.jackson.annotation.JsonProperty;

//Clase S3
public record JwtResponse(
        @JsonProperty(value = "access_token") String accessToken,
        String token,
        String userName,
        String nombre,
        String apellido,
        String rol
) {
    public JwtResponse(String token) {
        this(token, token, null, null, null, null);
    }
}
