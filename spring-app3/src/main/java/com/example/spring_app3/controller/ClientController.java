

package com.example.spring_app3.controller;

import com.example.spring_app3.dto.OrderDTO;
import com.example.spring_app3.dto.OrderResponseDTO;
import com.example.spring_app3.model.Order;

import com.example.spring_app3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/client")
@RequiredArgsConstructor
public class ClientController {
    private final OrderService orderService;


    @PostMapping("/orders")
    @PreAuthorize("hasRole('CLIENT')")
    public ResponseEntity<OrderResponseDTO> createOrder(@Valid @RequestBody OrderDTO orderDTO,
                                                        @AuthenticationPrincipal UserDetails userDetails) {
        System.out.println("Controller start");
        Order order = orderService.createOrderForUser(orderDTO, userDetails.getUsername());
        return ResponseEntity.ok(OrderResponseDTO.fromEntity(order));
    }

    @GetMapping("/orders")
    @PreAuthorize("hasRole('CLIENT')")
    public ResponseEntity<List<OrderResponseDTO>> getMyOrders(@AuthenticationPrincipal UserDetails userDetails){
        List<Order> orders = orderService.getUserOrdersByEmail(userDetails.getUsername());
        return ResponseEntity.ok(orders.stream().map(OrderResponseDTO::fromEntity).collect(Collectors.toList()));
    }

    @GetMapping("/orders/{id}")
    @PreAuthorize("hasRole('CLIENT')")
    public ResponseEntity<OrderResponseDTO> getOrder(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails){
        Order order = orderService.getOrderByIdForUser(id, userDetails.getUsername());
        return ResponseEntity.ok(OrderResponseDTO.fromEntity(order));
    }

    @GetMapping("/orders/{orderId}/status")
    @PreAuthorize("hasRole('CLIENT')")
    public ResponseEntity<String> getOrderStatus(@PathVariable Long orderId, @AuthenticationPrincipal UserDetails userDetails){
        String status = orderService.getOrderStatusForUser(orderId, userDetails.getUsername());
        return ResponseEntity.ok(status);
    }


}

