
package com.example.spring_app3.service;
import com.example.spring_app3.dto.PizzaDTO;
import com.example.spring_app3.model.Ingredient;
import com.example.spring_app3.model.Pizza;
import com.example.spring_app3.repository.IngredientRepository;
import com.example.spring_app3.repository.PizzaRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PizzaService {
    private final PizzaRepository pizzaRepository;
    private final IngredientRepository ingredientRepository;

    public List<Pizza> getAll(){
        return pizzaRepository.findAll();
    }

    public Pizza getById(Long id){
        return pizzaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pizza not found with id: " + id));
    }

    public Pizza createPizza(@Valid PizzaDTO pizzaDTO){
        Pizza pizza = new Pizza();
        pizza.setName(pizzaDTO.getName());
        pizza.setPrice(pizzaDTO.getPrice());
        pizza.setDescription(pizzaDTO.getDescription());
        pizza.setWeight(pizzaDTO.getWeight());
        pizza.setUrl(pizzaDTO.getUrl());

        List<Ingredient> ingredients = new ArrayList<>();
        if (pizzaDTO.getIngredientIds() != null && !pizzaDTO.getIngredientIds().isEmpty()) {
            ingredients = ingredientRepository.findAllById(pizzaDTO.getIngredientIds());
        }

        pizza.setIngredients(ingredients);

        return pizzaRepository.save(pizza);
    }

    public Pizza updatePizza(Long id, PizzaDTO pizzaDTO) {
        Pizza pizza = getById(id);
        pizza.setName(pizzaDTO.getName());
        pizza.setPrice(pizzaDTO.getPrice());
        pizza.setDescription(pizzaDTO.getDescription());
        pizza.setWeight(pizzaDTO.getWeight());

        List<Ingredient> ingredients = new ArrayList<>();
        if (pizzaDTO.getIngredientIds() != null && !pizzaDTO.getIngredientIds().isEmpty()) {
            ingredients = ingredientRepository.findAllById(pizzaDTO.getIngredientIds());
        }

        pizza.getIngredients().clear();
        pizza.getIngredients().addAll(ingredients);

        if (pizzaDTO.getUrl() != null && !pizzaDTO.getUrl().trim().isEmpty()) {
            pizza.setUrl(pizzaDTO.getUrl());
        }

        return pizzaRepository.save(pizza);
    }

    public void deletePizza(Long id) {
        Pizza p = getById(id);
        pizzaRepository.delete(p);
    }
}
