package com.mediprocesos.prueba.service;

import com.mediprocesos.prueba.dto.EmployeeRequestDTO;
import com.mediprocesos.prueba.dto.EmployeeResponseDTO;

import java.util.List;

public interface EmployeeService {
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO requestDTO);
    List<EmployeeResponseDTO> getAllEmployee();
    EmployeeResponseDTO getEmployeeById(Integer id);
    EmployeeResponseDTO updateEmployee(Integer id, EmployeeRequestDTO requestDTO);
    void deleteEmployee(Integer id);
}
