package com.example.spring_app3.dto;

import com.example.spring_app3.model.Ingredient;
import com.example.spring_app3.model.Pizza;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class PizzaResponseDTO {
    private Long id;
    private String name;
    private BigDecimal price;
    private Integer weight;
    private List<String> ingredientNames;
    private String url;


    public static PizzaResponseDTO fromEntity(Pizza p) {
        PizzaResponseDTO dto = new PizzaResponseDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setWeight(p.getWeight());
        dto.setIngredientNames(p.getIngredients().stream().map(Ingredient::getName).toList());

        return dto;
    }


}