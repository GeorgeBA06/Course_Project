package com.example.spring_app3.controller;

import com.example.spring_app3.dto.AuthRequestDTO;
import com.example.spring_app3.dto.AuthResponseDTO;

import com.example.spring_app3.dto.UserDTO;
import com.example.spring_app3.model.LoginRequest;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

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

//    @PostMapping("/logout")
//    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response){
//        try{
//            request.getSession().invalidate();
//
//            SecurityContextHolder.clearContext();
//
//
//            return ResponseEntity.ok("Logout successful");
//        } catch (Exception e) {
//                        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Error during logout!");
//        }
//    }
}
