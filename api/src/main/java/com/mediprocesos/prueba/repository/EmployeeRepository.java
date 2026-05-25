package com.mediprocesos.prueba.repository;


import com.mediprocesos.prueba.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
