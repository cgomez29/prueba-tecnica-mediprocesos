package com.mediprocesos.prueba.service;

import com.mediprocesos.prueba.dto.LoginResponseDTO;
import com.mediprocesos.prueba.dto.LoginRequestDTO;

public interface AuthService {

    LoginResponseDTO login(LoginRequestDTO rquestDTO);
    void logout();
}
