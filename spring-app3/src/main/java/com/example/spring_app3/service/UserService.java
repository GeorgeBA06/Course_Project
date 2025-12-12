

package com.example.spring_app3.service;

import com.example.spring_app3.dto.AuthResponseDTO;
import com.example.spring_app3.dto.UserDTO;
import com.example.spring_app3.model.User;
import com.example.spring_app3.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthService authService; // чтобы возвращать токен после регистрации
    private final com.example.spring_app3.security.JwtUtil jwtUtil;

    public User createUserEntity(UserDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists");
        }
        User u = new User();
        u.setEmail(dto.getEmail());
        u.setName(dto.getName());
        u.setPhoneNumber(dto.getPhoneNumber());
        u.setRole(dto.getRole() != null ? dto.getRole() : com.example.spring_app3.model.Role.ROLE_CLIENT);
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        return userRepository.save(u);
    }

    // Регистрация + сразу вернуть токен + инфо о пользователе
    public AuthResponseDTO registerAndReturnAuth(UserDTO dto) {
        User saved = createUserEntity(dto);
        String token = jwtUtil.generateToken(saved.getEmail(), saved.getRole().name());
        return AuthResponseDTO.builder()
                .token(token)
                .id(saved.getId())
                .email(saved.getEmail())
                .name(saved.getName())
                .phoneNumber(saved.getPhoneNumber())
                .role(saved.getRole())
                .build();
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }


}
