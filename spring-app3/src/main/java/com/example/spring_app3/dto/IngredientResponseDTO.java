package com.example.spring_app3.dto;

import com.example.spring_app3.model.Ingredient;
import lombok.Data;

@Data
public class IngredientResponseDTO {
    private Long id;
    private String name;

    public static IngredientResponseDTO fromEntity(Ingredient ingredient) {
        IngredientResponseDTO dto = new IngredientResponseDTO();
        dto.setId(ingredient.getId());
        dto.setName(ingredient.getName());
        return dto;
    }
}