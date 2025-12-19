package com.example.spring_app3.controller;

import com.example.spring_app3.dto.AuthRequestDTO;
import com.example.spring_app3.dto.AuthResponseDTO;

import com.example.spring_app3.dto.UserDTO;

import com.example.spring_app3.model.User;
import com.example.spring_app3.service.AuthService;
import com.example.spring_app3.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody AuthRequestDTO request) {
        AuthResponseDTO response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@Valid @RequestBody UserDTO userDTO) {
        AuthResponseDTO response = userService.registerAndReturnAuth(userDTO);
        return ResponseEntity.status(201).body(response);
    }


}
