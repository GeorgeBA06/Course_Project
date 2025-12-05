package com.example.spring_app3.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Pizza {
    @Id
    @GeneratedValue
    private Long id;

    @ElementCollection(targetClass = Ingredient.class)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "pizza_ingredients", joinColumns = @JoinColumn(name = "pizza_id"))
    @Column(name = "ingredient")
    private List<Ingredient> ingredients;

    private String name;

    private java.math.BigDecimal price;
}
