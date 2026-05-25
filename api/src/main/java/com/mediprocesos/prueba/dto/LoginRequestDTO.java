package com.mediprocesos.prueba.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
        @NotBlank(message = "El nombre no puede estar vacío")
        String username,
        String password
) {
}
