
package com.example.spring_app3.service;

import com.example.spring_app3.dto.PizzaDTO;
import com.example.spring_app3.model.Ingredient;
import com.example.spring_app3.model.Pizza;
import com.example.spring_app3.repository.PizzaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class PizzaService {
    private final PizzaRepository pizzaRepository;

    public List<Pizza> getAll(){
        return pizzaRepository.findAll();
    }

    public Pizza getById(Long id){
        return pizzaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pizza not found with id: " + id));
    }

    public Pizza createPizza(PizzaDTO pizzaDTO){
        Pizza pizza = new Pizza();
        pizza.setName(pizzaDTO.getName());
        pizza.setPrice(pizzaDTO.getPrice());

        List<String> ingredientStrings = pizzaDTO.getIngredients() == null ? Collections.emptyList() : pizzaDTO.getIngredients();
        List<Ingredient> ingredients = ingredientStrings.stream()
                .map(this::convertToIngredient)
                .collect(Collectors.toList());
        pizza.setIngredients(ingredients);

        return pizzaRepository.save(pizza);
    }

    public Pizza updatePizza(Long id, PizzaDTO pizzaDTO) {
        Pizza pizza = getById(id);
        pizza.setName(pizzaDTO.getName());
        pizza.setPrice(pizzaDTO.getPrice());

        List<String> ingredientStrings = pizzaDTO.getIngredients() == null ? Collections.emptyList() : pizzaDTO.getIngredients();
        List<Ingredient> ingredients = ingredientStrings.stream()
                .map(this::convertToIngredient)
                .collect(Collectors.toList());
        pizza.setIngredients(ingredients);

        return pizzaRepository.save(pizza);
    }

    public void deletePizza(Long id) {
        Pizza p = getById(id);
        pizzaRepository.delete(p);
    }

    private Ingredient convertToIngredient(String ingredientString){
        if (ingredientString == null) {
            throw new IllegalArgumentException("Ingredient string is null");
        }
        try {
            return Ingredient.valueOf(ingredientString.trim().toUpperCase());
        }catch (IllegalArgumentException e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Ingredient: " + ingredientString);
        }
    }
}


