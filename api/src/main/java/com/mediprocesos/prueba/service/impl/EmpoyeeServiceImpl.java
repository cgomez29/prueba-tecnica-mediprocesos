package com.mediprocesos.prueba.service.impl;

import com.mediprocesos.prueba.dto.EmployeeRequestDTO;
import com.mediprocesos.prueba.dto.EmployeeResponseDTO;
import com.mediprocesos.prueba.exception.ResourceNotFoundException;
import com.mediprocesos.prueba.mapper.EmployeeMapper;
import com.mediprocesos.prueba.model.Employee;
import com.mediprocesos.prueba.repository.EmployeeRepository;
import com.mediprocesos.prueba.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmpoyeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO requestDTO) {
        Employee employee = employeeMapper.toEmployee(requestDTO);

        Employee savedEmployee = employeeRepository.save(employee);

        log.info("Employee {} guardado", savedEmployee.getFirstName());

        return employeeMapper.toEmployeeResponseDTO(savedEmployee);
    }

    @Override
    public List<EmployeeResponseDTO> getAllEmployee() {
        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toEmployeeResponseDTO)
                .toList();
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(Integer id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Employee", "id", id)
        );

        return employeeMapper.toEmployeeResponseDTO(employee);
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Integer id, EmployeeRequestDTO requestDTO) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Employee", "id", id)
        );

        employeeMapper.updateEmployee(requestDTO, employee);

        Employee updateEmployee = employeeRepository.save(employee);

        log.info("Employee {} actualizado", updateEmployee.getFirstName());

        return employeeMapper.toEmployeeResponseDTO(updateEmployee);
    }

    @Override
    public void deleteEmployee(Integer id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee", "id", id);
        }

        employeeRepository.deleteById(id);

        log.info("Employee con id: {} eliminado", id);
    }
}
