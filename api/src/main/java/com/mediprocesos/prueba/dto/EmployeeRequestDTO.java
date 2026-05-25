package com.mediprocesos.prueba.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record EmployeeRequestDTO(
        @NotBlank(message = "El nombre no puede estar vacío")
        String firstName,
        @NotBlank(message = "El nombre no puede estar vacío")
        String lastName,
        LocalDate birthDate,
        @NotBlank(message = "El género no puede estar vacío")
        @Pattern(
                regexp = "^[MF]$",
                message = "El género solo puede ser M o F"
        )
        String gender,
        @NotBlank(message = "El número de identificación no puede estar vacío")
        String identificationNumber
) {

}
