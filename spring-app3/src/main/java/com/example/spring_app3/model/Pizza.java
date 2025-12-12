package com.example.spring_app3.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Pizza {
    @Id
    @GeneratedValue
    private Long id;

//    @ElementCollection(targetClass = Ingredient.class)
//    @Enumerated(EnumType.STRING)

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "pizza_ingredients",
            joinColumns = @JoinColumn(name = "pizza_id"),
            inverseJoinColumns = @JoinColumn(name = "ingredient_id")
    )
    private List<Ingredient> ingredients;

    private String name;

    private Integer weight;

    private java.math.BigDecimal price;

    @Column(unique = true, nullable = true)
    private String url;
}
