package com.example.spring_app3.dto;

import com.example.spring_app3.model.Role;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data

public class UserDTO {
//    private String name;
//    private String email;
//    private String phoneNumber;
//    private List<Long> ordersIds;
//    private String password;

    @NotEmpty(message = "Name should not be empty")
    @Size(min = 3, message = "Name should contain more than 3 letters")
    private String name;

    @NotEmpty(message = "Email should not be empty")
    @Email
    private String email;

    @NotEmpty(message = "Phone number should not be empty")
    @Size(min = 13, max = 13, message = "Phone number should consist of 13 symbols")
    private String phoneNumber;

    @NotEmpty(message = "Password should not be empty")
    private String password;

    private Role role = Role.ROLE_CLIENT;
}
