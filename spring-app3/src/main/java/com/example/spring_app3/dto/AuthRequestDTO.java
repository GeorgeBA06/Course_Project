package com.example.spring_app3.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class AuthRequestDTO {
    @NotEmpty
    @Email
    private String email;


    @NotEmpty
    private String password;


}
