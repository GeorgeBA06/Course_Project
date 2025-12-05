package com.example.spring_app3.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Entity(name = "user_data")
@Data
public class User {
    @Id
    @GeneratedValue
    private Long id;

    @NotEmpty(message = "Email should not be empty")
    @Email
    private String email;

    @NotEmpty(message = "Phone number should not be empty")
    @Size(min = 13, max = 13, message = "Phone number should consist of 13 symbols")
    private String phoneNumber;

    @NotEmpty(message = "Phone number should not be empty")
    @Size(min = 3, message = "Name should contain more than 3 letters")
    private String name;

    @OneToMany(mappedBy = "user")
    private List<Order> orders;

    @Enumerated(EnumType.STRING)
    private Role role = Role.ROLE_CLIENT;

    @JsonIgnore
    private String password;


}
