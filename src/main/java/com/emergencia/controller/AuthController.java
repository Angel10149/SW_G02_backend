package com.emergencia.controller;

import com.emergencia.config.JwtService;
import com.emergencia.dto.LoginRequestDTO;
import com.emergencia.dto.LoginResponseDTO;
import com.emergencia.model.Usuario;
import com.emergencia.repository.IUsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Inicio de sesión del sistema")
public class AuthController {

    private final IUsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Operation(summary = "Iniciar sesión", description = "Valida usuario y contraseña y retorna el token JWT con el rol.")
    @ApiResponse(responseCode = "200", description = "Login correcto")
    @ApiResponse(responseCode = "401", description = "Usuario o contraseña incorrectos")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
        Usuario usuario = usuarioRepository.findByUserName(request.userName())
                .filter(u -> Boolean.TRUE.equals(u.getEnabled())
                        && passwordEncoder.matches(request.password(), u.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Usuario o contraseña incorrectos"));

        String token = jwtService.generate(usuario.getUserName(), usuario.getRol().getCodigo());
        return ResponseEntity.ok(new LoginResponseDTO(
                token, usuario.getUserName(), usuario.getNombre(),
                usuario.getApellido(), usuario.getRol().getCodigo()));
    }
}