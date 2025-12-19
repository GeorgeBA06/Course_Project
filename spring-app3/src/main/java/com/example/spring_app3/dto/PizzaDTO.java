package com.example.spring_app3.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PizzaDTO {
   // private Long id;

//    @NotNull(message = "Вес не может быть null")
    @Min(value = 1, message = "Вес должен быть положительным")
    private Integer weight;

    @NotEmpty
    private String name;

    @NotNull
    private BigDecimal price;

//  TODO проверка на NotEmpty
    private List<Long> ingredientIds;

    private String description;

    private String url;
}
