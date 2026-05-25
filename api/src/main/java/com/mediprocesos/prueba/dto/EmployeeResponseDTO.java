package com.mediprocesos.prueba.dto;

import java.time.LocalDate;

public record EmployeeResponseDTO(
        Integer employeeId,
        String firstName,
        String lastName,
        LocalDate birthDate,
        String gender,
        String identificationNumber
) {
}
