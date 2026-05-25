package com.mediprocesos.prueba.controller;

import com.mediprocesos.prueba.dto.EmployeeRequestDTO;
import com.mediprocesos.prueba.dto.EmployeeResponseDTO;
import com.mediprocesos.prueba.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private EmployeeService employeeService;

    @Test
    void createEmployee() throws Exception {

        EmployeeRequestDTO requestDTO = new EmployeeRequestDTO(
                "Cristian",
                "Gomez",
                LocalDate.of(1998, 1, 1),
                "M",
                "123456"
        );

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO(
                1,
                "Cristian",
                "Gomez",
                LocalDate.of(1998, 1, 1),
                "M",
                "123456"
        );

        when(employeeService.createEmployee(requestDTO))
                .thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/employee")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.employeeId").value(1))
                .andExpect(jsonPath("$.firstName").value("Cristian"))
                .andExpect(jsonPath("$.lastName").value("Gomez"));
    }

    @Test
    void getAllEmployee() throws Exception {

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO(
                1,
                "Cristian",
                "Gomez",
                LocalDate.of(1998, 1, 1),
                "M",
                "123456"
        );

        when(employeeService.getAllEmployee())
                .thenReturn(List.of(responseDTO));

        mockMvc.perform(get("/api/v1/employee"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].employeeId").value(1))
                .andExpect(jsonPath("$[0].firstName").value("Cristian"))
                .andExpect(jsonPath("$[0].lastName").value("Gomez"));
    }
}