package com.emergencia.dto;

public record LoginResponseDTO(String token, String userName, String nombre, String apellido, String rol) {
}