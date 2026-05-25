package com.mediprocesos.prueba.service.impl;

import com.mediprocesos.prueba.dto.LoginResponseDTO;
import com.mediprocesos.prueba.dto.LoginRequestDTO;
import com.mediprocesos.prueba.model.User;
import com.mediprocesos.prueba.repository.UserRepository;
import com.mediprocesos.prueba.service.AuthService;
import com.mediprocesos.prueba.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final JwtService jwtService;


    @Override
    public LoginResponseDTO login(LoginRequestDTO requestDTO) {
        User user = userRepository.findByUsername(requestDTO.username())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!user.getPassword().equals(requestDTO.password())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        String token = jwtService.generateToken(user.getUsername());

        return new LoginResponseDTO(user.getUsername(), token);

    }

    @Override
    public void logout() {

    }
}
