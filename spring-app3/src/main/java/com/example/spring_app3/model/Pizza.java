package com.example.spring_app3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Pizza {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
    @JoinTable(
            name = "pizza_ingredients",
            joinColumns = @JoinColumn(name = "pizza_id"),
            inverseJoinColumns = @JoinColumn(name = "ingredient_id")
    )
    private List<Ingredient> ingredients;

    private String name;

    @Min(value = 100, message = "Вес должен быть не менее 100 грамм")
    @Max(value = 2000, message = "Вес не может превышать 2 кг")
    private Integer weight;

    @NotNull(message = "Цена обязательна")
    @Positive(message = "Цена должна быть положительной")
    private java.math.BigDecimal price;

    private String description;

    @Column(unique = true, nullable = true)
    private String url;
}
