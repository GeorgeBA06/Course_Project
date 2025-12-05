package com.example.spring_app3.dto;

import com.example.spring_app3.model.Ingredient;
import com.example.spring_app3.model.Pizza;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class PizzaResponseDTO {
    private Long id;
    private String name;
    private BigDecimal price;
    private List<Ingredient> ingredients;


    public static PizzaResponseDTO fromEntity(Pizza p) {
        PizzaResponseDTO dto = new PizzaResponseDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setIngredients(p.getIngredients());
        return dto;
    }


}
