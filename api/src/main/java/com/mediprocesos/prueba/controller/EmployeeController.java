package com.mediprocesos.prueba.controller;

import com.mediprocesos.prueba.dto.EmployeeRequestDTO;
import com.mediprocesos.prueba.dto.EmployeeResponseDTO;
import com.mediprocesos.prueba.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST encargado de la gestión de empleados.
 * <p>
 * Proporciona endpoints para crear, consultar, actualizar
 * y eliminar empleados del sistema.
 * </p>
 *
 * Base URL: /api/v1/employee
 *
 * @author Cristian Gomez
 * @since 1.0
 */
@Tag(
        name = "Empleados",
        description = "Endpoints para gestionar empleados"
)
@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {

    /**
     * Servicio encargado de la lógica de negocio de empleados.
     */
    private final EmployeeService employeeService;

    /**
     * Crea un nuevo empleado.
     *
     * @param requestDTO datos del empleado a registrar
     * @return información del empleado creado
     */
    @Operation(
            summary = "Crear empleado",
            description = "Registra un nuevo empleado en el sistema."
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponseDTO createEmployee(
            @RequestBody @Valid EmployeeRequestDTO requestDTO) {

        return employeeService.createEmployee(requestDTO);
    }

    /**
     * Obtiene la lista de todos los empleados registrados.
     *
     * @return lista de empleados
     */
    @Operation(summary = "Listar empleados")
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<EmployeeResponseDTO> getAllsEmployee() {

        return employeeService.getAllEmployee();
    }

    /**
     * Obtiene un empleado por su identificador.
     *
     * @param id identificador único del empleado
     * @return empleado encontrado
     */
    @Operation(
            summary = "Obtener empleado por ID"
    )
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeResponseDTO getEmployeeById(
            @PathVariable Integer id) {

        return employeeService.getEmployeeById(id);
    }

    /**
     * Actualiza la información de un empleado existente.
     *
     * @param id identificador del empleado a actualizar
     * @param requestDTO nuevos datos del empleado
     * @return empleado actualizado
     */
    @Operation(
            summary = "Actualizar empleado"
    )
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeResponseDTO updateEmployee(
            @PathVariable Integer id,
            @RequestBody @Valid EmployeeRequestDTO requestDTO) {

        return employeeService.updateEmployee(id, requestDTO);
    }

    /**
     * Elimina un empleado por su identificador.
     *
     * @param id identificador del empleado a eliminar
     */
    @Operation(
            summary = "Eliminar empleado"
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployeeById(
            @PathVariable Integer id) {

        employeeService.deleteEmployee(id);
    }

}