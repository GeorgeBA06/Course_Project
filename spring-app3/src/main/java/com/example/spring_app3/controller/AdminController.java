package com.example.spring_app3.controller;

import com.example.spring_app3.dto.*;
import com.example.spring_app3.model.Ingredient;
import com.example.spring_app3.model.Order;
import com.example.spring_app3.model.Pizza;
import com.example.spring_app3.model.Status;
import com.example.spring_app3.service.AdminService;
import com.example.spring_app3.service.OrderService;
import com.example.spring_app3.service.PizzaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;
    private final PizzaService pizzaService;
    private final OrderService orderService;

    private static final String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads/";

    @GetMapping("/pizzas")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<PizzaResponseDTO>> getMenu() {
        return ResponseEntity.ok(pizzaService.getAll().stream()
                .map(PizzaResponseDTO::fromEntity)
                .collect(Collectors.toList()));
    }

    @GetMapping("/pizzas/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PizzaResponseDTO> getPizza(@PathVariable Long id) {
        Pizza p = pizzaService.getById(id);
        return ResponseEntity.ok(PizzaResponseDTO.fromEntity(p));
    }

    @PostMapping(value = "/pizzas", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PizzaResponseDTO> addPizza(
            @RequestPart(value = "pizza") PizzaDTO pizzaDTO,
            @RequestPart(value = "image", required = false) MultipartFile image) {

        if (image != null && !image.isEmpty()) {
            String imageUrl = saveImage(image);
            pizzaDTO.setUrl(imageUrl);
        }

        Pizza pizza = pizzaService.createPizza(pizzaDTO);
        return ResponseEntity.ok(PizzaResponseDTO.fromEntity(pizza));
    }

    @PutMapping(value = "/pizzas/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PizzaResponseDTO> updatePizza(
            @PathVariable Long id,
            @Valid @RequestPart("pizza") PizzaDTO pizzaDTO,
            @RequestPart(value = "image", required = false) MultipartFile image) {

        if (image != null && !image.isEmpty()) {
            Pizza existingPizza = pizzaService.getById(id);
            if (existingPizza.getUrl() != null) {
                deleteImage(existingPizza.getUrl());
            }

            String imageUrl = saveImage(image);
            pizzaDTO.setUrl(imageUrl);
        } else {
            Pizza existingPizza = pizzaService.getById(id);
            pizzaDTO.setUrl(existingPizza.getUrl());
        }

        return ResponseEntity.ok(PizzaResponseDTO.fromEntity(adminService.updatePizza(id, pizzaDTO)));
    }

    @DeleteMapping("/pizzas/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePizza(@PathVariable Long id) {
        Pizza pizza = pizzaService.getById(id);
        if (pizza.getUrl() != null) {
            deleteImage(pizza.getUrl());
        }

        adminService.deletePizza(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/orders")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {
        List<Order> orders = adminService.getAllOrders();
        return ResponseEntity.ok(orders.stream()
                .map(OrderResponseDTO::fromEntity)
                .collect(Collectors.toList()));
    }

    @PutMapping("/orders/{orderId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<OrderResponseDTO> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestParam String status) {
        Status st;
        try {
            st = Status.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST, "Invalid status");
        }
        Order updated = adminService.updateOrderStatus(orderId, st);
        return ResponseEntity.ok(OrderResponseDTO.fromEntity(updated));
    }

    @GetMapping("/orders/date/{date}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByDate(@PathVariable String date) {
        List<Order> orders = orderService.getOrdersByDate(date);
        List<OrderResponseDTO> dtos = orders.stream()
                .map(OrderResponseDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/orders/number/{orderNumber}/date/{date}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<OrderResponseDTO> getOrderByNumberAndDate(
            @PathVariable Integer orderNumber,
            @PathVariable String date) {
        Order order = orderService.getOrderByNumberAndDate(orderNumber, date);
        return ResponseEntity.ok(OrderResponseDTO.fromEntity(order));
    }

    @GetMapping("/ingredients")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<IngredientResponseDTO>> getAllIngredients() {
        List<Ingredient> ingredients = adminService.getAllIngredients();
        List<IngredientResponseDTO> dtos = ingredients.stream()
                .map(IngredientResponseDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping("/ingredients")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<IngredientResponseDTO> createIngredient(@RequestBody IngredientDTO ingredientDTO) {
        Ingredient ingredient = adminService.createIngredient(ingredientDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(IngredientResponseDTO.fromEntity(ingredient));
    }

    @DeleteMapping("/ingredients/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteIngredient(@PathVariable Long id) {
        adminService.deleteIngredient(id);
        return ResponseEntity.noContent().build();
    }

    private String saveImage(MultipartFile image) {
        try {
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String originalFilename = image.getOriginalFilename();
            String fileExtension = originalFilename != null
                    ? originalFilename.substring(originalFilename.lastIndexOf("."))
                    : ".jpg";
            String filename = UUID.randomUUID().toString() + fileExtension;

            Path filePath = uploadPath.resolve(filename);
            Files.copy(image.getInputStream(), filePath);

            return "/uploads/" + filename;
        } catch (IOException e) {
            throw new RuntimeException("Failed to save image", e);
        }
    }

    private void deleteImage(String imageUrl) {
        try {
            if (imageUrl != null && imageUrl.startsWith("/uploads/")) {
                String filename = imageUrl.substring("/uploads/".length());
                Path filePath = Paths.get(UPLOAD_DIR).resolve(filename);
                Files.deleteIfExists(filePath);
            }
        } catch (IOException e) {
            System.err.println("Failed to delete image: " + e.getMessage());
        }
    }
}