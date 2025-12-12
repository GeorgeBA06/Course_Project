package com.example.spring_app3.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

@Entity
@Data
public class Ingredient {

    @Id
    @GeneratedValue
    private Long id;

    @Column
    private String name;


}
