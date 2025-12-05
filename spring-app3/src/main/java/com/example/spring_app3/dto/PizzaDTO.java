package com.example.spring_app3.dto;

import com.example.spring_app3.model.Ingredient;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class PizzaDTO {
   // private Long id;
    @NotEmpty
    private String name;

    @NotNull
    private BigDecimal price;

    @NotEmpty
    private List<String> ingredients;
}
