package com.example.demo.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginDTO;
import com.example.demo.exception.UnauthorizedException;
import com.example.demo.security.JwtService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthenticationService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    
    public String handleLogin(LoginDTO userDTO) {
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
            		userDTO.getUsername(),
            		userDTO.getPassword())
                );
        }
        catch (AuthenticationException e) {
            throw new UnauthorizedException("Sai tên đăng nhập hoặc mật khẩu!");
        }
        String token = jwtService.generateToken(userDTO.getUsername());
        return token;
    }
}