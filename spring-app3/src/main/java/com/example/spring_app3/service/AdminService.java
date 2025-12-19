
package com.example.spring_app3.service;

import com.example.spring_app3.dto.IngredientDTO;
import com.example.spring_app3.dto.PizzaDTO;
import com.example.spring_app3.model.Ingredient;
import com.example.spring_app3.model.Order;
import com.example.spring_app3.model.Pizza;
import com.example.spring_app3.model.Status;
import com.example.spring_app3.repository.IngredientRepository;
import com.example.spring_app3.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final OrderRepository orderRepository;
    private final com.example.spring_app3.service.PizzaService pizzaService;
    private final com.example.spring_app3.repository.PizzaRepository pizzaRepository;
    private final IngredientRepository ingredientRepository;

    public Order updateOrderStatus(Long id, Status status) {
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatusStage(status);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    public com.example.spring_app3.model.Pizza updatePizza(Long id, PizzaDTO dto) {
        return pizzaService.updatePizza(id, dto);
    }

    public void deletePizza(Long id){
        pizzaService.deletePizza(id);
    }

    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll();
    }

    public Ingredient createIngredient(IngredientDTO ingredientDTO) {
        Ingredient ingredient = new Ingredient();
        ingredient.setName(ingredientDTO.getName());
        return ingredientRepository.save(ingredient);
    }

    public void deleteIngredient(Long id) {
        Ingredient ingredient = ingredientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingredient not found"));

        List<Pizza> pizzasWithIngredient = pizzaRepository.findAllByIngredients(ingredient);
        if (!pizzasWithIngredient.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Cannot delete ingredient because it is used in " + pizzasWithIngredient.size() + " pizza(s)");
        }

        ingredientRepository.delete(ingredient);
    }
}

