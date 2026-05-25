package com.mediprocesos.prueba.mapper;

import com.mediprocesos.prueba.dto.EmployeeRequestDTO;
import com.mediprocesos.prueba.dto.EmployeeResponseDTO;
import com.mediprocesos.prueba.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    Employee toEmployee(EmployeeRequestDTO requestDTO);

    EmployeeResponseDTO toEmployeeResponseDTO(Employee employee);

    @Mapping(target = "employeeId", ignore = true)
    void updateEmployee(EmployeeRequestDTO requestDTO, @MappingTarget Employee employee);

}
