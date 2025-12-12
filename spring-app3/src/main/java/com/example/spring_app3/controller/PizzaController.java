
package com.example.spring_app3.controller;

import com.example.spring_app3.dto.PizzaDTO;
import com.example.spring_app3.dto.PizzaResponseDTO;
import com.example.spring_app3.model.Pizza;
import com.example.spring_app3.service.PizzaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/pizzas")
@RequiredArgsConstructor
public class PizzaController {
    private final PizzaService pizzaService;


    @GetMapping
    public ResponseEntity<List<PizzaResponseDTO>> getAll() {
        List<PizzaResponseDTO> list = pizzaService.getAll().stream()
                .map(PizzaResponseDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PizzaResponseDTO> createPizza(@Valid @RequestBody PizzaDTO pizzaDTO){
        Pizza pizza = pizzaService.createPizza(pizzaDTO);
        return ResponseEntity.ok(PizzaResponseDTO.fromEntity(pizza));
    }


}

