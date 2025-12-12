package com.example.spring_app3.dto;

import com.example.spring_app3.model.Order;
import com.example.spring_app3.model.Pizza;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class OrderResponseDTO {
    private Long id;
    private String userEmail;
    private Integer orderNumber;
    private LocalDate orderTime;
    private List<Pizza> pizzas;
    private BigDecimal sum;
    private String status;


    public static OrderResponseDTO fromEntity(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(order.getId());
        dto.setUserEmail(order.getUser().getEmail());
        dto.setOrderNumber(order.getOrderNumber());
        dto.setOrderTime(order.getOrderTime());
        dto.setPizzas(order.getPizzas());
        dto.setSum(order.getSumOfTheOrder());
        dto.setStatus(order.getStatusStage().name());
        return dto;
    }


}
