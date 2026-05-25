package com.mediprocesos.prueba.controller;

import com.mediprocesos.prueba.dto.LoginRequestDTO;
import com.mediprocesos.prueba.dto.LoginResponseDTO;
import com.mediprocesos.prueba.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST encargado de la autenticación de usuarios.
 * <p>
 * Proporciona endpoints para el inicio de sesión
 * y generación de tokens de autenticación.
 * </p>
 *
 * Base URL: /api/v1/auth
 *
 * @author Cristian Gomez
 * @since 1.0
 */
@Tag(
        name = "Autenticación",
        description = "Endpoints para login y generación de token JWT"
)
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    /**
     * Servicio encargado de la lógica de autenticación.
     */
    private final AuthService authService;

    /**
     * Realiza el proceso de autenticación de un usuario.
     * <p>
     * Valida las credenciales enviadas y retorna
     * la información de autenticación junto con el token JWT.
     * </p>
     *
     * @param request credenciales de acceso del usuario
     * @return información del usuario autenticado y token JWT
     */
    @Operation(
            summary = "Iniciar sesión",
            description = "Valida las credenciales del usuario y retorna un token JWT."
    )
    @PostMapping("/login")
    public LoginResponseDTO login(
            @RequestBody LoginRequestDTO request) {

        return authService.login(request);
    }

}