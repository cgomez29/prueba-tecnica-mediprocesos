package com.mediprocesos.prueba.service.impl;

import com.mediprocesos.prueba.dto.EmployeeRequestDTO;
import com.mediprocesos.prueba.dto.EmployeeResponseDTO;
import com.mediprocesos.prueba.exception.ResourceNotFoundException;
import com.mediprocesos.prueba.mapper.EmployeeMapper;
import com.mediprocesos.prueba.model.Employee;
import com.mediprocesos.prueba.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmpoyeeServiceImpl employeeService;

    @Test
    void createEmployee() {
        EmployeeRequestDTO requestDTO = new EmployeeRequestDTO(
                "Cristian",
                "Gomez",
                LocalDate.of(1998, 1, 1),
                "M",
                "123456"
        );

        Employee employee = new Employee();
        employee.setFirstName("Cristian");

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO(
                1,
                "Cristian",
                "Gomez",
                LocalDate.of(1998, 1, 1),
                "M",
                "123456"
        );

        when(employeeMapper.toEmployee(requestDTO)).thenReturn(employee);
        when(employeeRepository.save(employee)).thenReturn(employee);
        when(employeeMapper.toEmployeeResponseDTO(employee)).thenReturn(responseDTO);

        EmployeeResponseDTO result = employeeService.createEmployee(requestDTO);

        assertNotNull(result);
        assertEquals("Cristian", result.firstName());
    }

    @Test
    void getAllEmployee() {

        Employee employee = new Employee();
        employee.setFirstName("Cristian");

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO(
                1,
                "Cristian",
                "Gomez",
                LocalDate.of(1998, 1, 1),
                "M",
                "123456"
        );

        when(employeeRepository.findAll()).thenReturn(List.of(employee));
        when(employeeMapper.toEmployeeResponseDTO(employee)).thenReturn(responseDTO);

        List<EmployeeResponseDTO> result = employeeService.getAllEmployee();

        assertEquals(1, result.size());
        assertEquals("Cristian", result.getFirst().firstName());
    }

    @Test
    void getEmployeeById() {

        Integer id = 1;

        Employee employee = new Employee();
        employee.setEmployeeId(id);
        employee.setFirstName("Cristian");

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO(
                1,
                "Cristian",
                "Gomez",
                LocalDate.of(1998, 1, 1),
                "M",
                "123456"
        );

        when(employeeRepository.findById(id)).thenReturn(Optional.of(employee));
        when(employeeMapper.toEmployeeResponseDTO(employee)).thenReturn(responseDTO);

        EmployeeResponseDTO result = employeeService.getEmployeeById(id);

        assertNotNull(result);
        assertEquals("Cristian", result.firstName());
    }

    @Test
    void getEmployeeById_ShouldThrowException() {

        Integer id = 1;

        when(employeeRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(id));
    }

    @Test
    void updateEmployee() {

        Integer id = 1;

        EmployeeRequestDTO requestDTO = new EmployeeRequestDTO(
                "John",
                "Doe",
                LocalDate.of(1998, 5, 10),
                "M",
                "789456"
        );

        Employee employee = new Employee();
        employee.setEmployeeId(id);

        Employee updatedEmployee = new Employee();
        updatedEmployee.setEmployeeId(id);
        updatedEmployee.setFirstName("John");

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO(
                1,
                "John",
                "Doe",
                LocalDate.of(1998, 5, 10),
                "M",
                "789456"
        );

        when(employeeRepository.findById(id)).thenReturn(Optional.of(employee));
        when(employeeRepository.save(employee)).thenReturn(updatedEmployee);
        when(employeeMapper.toEmployeeResponseDTO(updatedEmployee)).thenReturn(responseDTO);

        EmployeeResponseDTO result = employeeService.updateEmployee(id, requestDTO);

        assertNotNull(result);
        assertEquals("John", result.firstName());
    }

    @Test
    void deleteEmployee() {

        Integer id = 1;

        when(employeeRepository.existsById(id)).thenReturn(true);

        assertDoesNotThrow(() -> employeeService.deleteEmployee(id));
    }

}