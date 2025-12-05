


package com.example.spring_app3.controller;

import com.example.spring_app3.dto.PizzaDTO;
import com.example.spring_app3.dto.PizzaResponseDTO;
import com.example.spring_app3.dto.OrderResponseDTO;
import com.example.spring_app3.model.Order;
import com.example.spring_app3.model.Pizza;
import com.example.spring_app3.model.Status;
import com.example.spring_app3.service.AdminService;
import com.example.spring_app3.service.OrderService;
import com.example.spring_app3.service.PizzaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;
    private final PizzaService pizzaService;
    private final OrderService orderService;


    @GetMapping("/menu")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<PizzaResponseDTO>> getMenu(){
        return ResponseEntity.ok(pizzaService.getAll().stream().map(PizzaResponseDTO::fromEntity).collect(Collectors.toList()));
    }

    @GetMapping("/menu/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PizzaResponseDTO> getPizza(@PathVariable Long id){
        Pizza p = pizzaService.getById(id);
        return ResponseEntity.ok(PizzaResponseDTO.fromEntity(p));
    }

    @PostMapping("/menu")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PizzaResponseDTO> addPizza(@Valid @RequestBody PizzaDTO pizzaDTO){
        Pizza pizza = pizzaService.createPizza(pizzaDTO);
        return ResponseEntity.ok(PizzaResponseDTO.fromEntity(pizza));
    }

    @PutMapping("/menu/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PizzaResponseDTO> updatePizza(@PathVariable Long id, @Valid @RequestBody PizzaDTO pizzaDTO){
        return ResponseEntity.ok(PizzaResponseDTO.fromEntity(adminService.updatePizza(id, pizzaDTO)));
    }

    @DeleteMapping("/menu/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePizza(@PathVariable Long id){
        adminService.deletePizza(id);
        return  ResponseEntity.noContent().build();
    }

    @GetMapping("/orders")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders(){
        List<Order> orders = adminService.getAllOrders();
        return ResponseEntity.ok(orders.stream().map(OrderResponseDTO::fromEntity).collect(Collectors.toList()));
    }

    @PutMapping("/orders/{orderId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<OrderResponseDTO> updateOrderStatus(@PathVariable Long orderId, @RequestParam String status){
        Status st;
        try {
            st = Status.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, "Invalid status");
        }
        Order updated = adminService.updateOrderStatus(orderId, st);
        return ResponseEntity.ok(OrderResponseDTO.fromEntity(updated));
    }


}

