

package com.example.spring_app3.service;

import com.example.spring_app3.dto.OrderDTO;
import com.example.spring_app3.model.*;
import com.example.spring_app3.repository.OrderRepository;
import com.example.spring_app3.repository.PizzaRepository;
import com.example.spring_app3.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final PizzaRepository pizzaRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final OrderNumberGenerator orderNumberGenerator;


    public Order createOrderForUser(OrderDTO dto, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Map<Long, Long> pizzaCountMap = dto.getPizzaIds().stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        List<Long> uniquePizzaIds = new ArrayList<>(pizzaCountMap.keySet());

        List<Pizza> uniquePizzas = pizzaRepository.findAllById(uniquePizzaIds);
        if (uniquePizzas.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No pizzas found with provided IDs");
        }

        Map<Long, Pizza> pizzaMap = uniquePizzas.stream()
                .collect(Collectors.toMap(Pizza::getId, Function.identity()));

        List<Pizza> pizzas = new ArrayList<>();
        for (Map.Entry<Long, Long> entry : pizzaCountMap.entrySet()) {
            Pizza pizza = pizzaMap.get(entry.getKey());
            if (pizza == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Pizza with id " + entry.getKey() + " not found");
            }
            for (long i = 0; i < entry.getValue(); i++) {
                pizzas.add(pizza);
            }
        }

        Order order;
        if (dto.getDeliveryAddress() != null && !dto.getDeliveryAddress().trim().isEmpty()) {
            DeliveryOrder d = new DeliveryOrder();
            d.setAddress(dto.getDeliveryAddress());
            order = d;
        } else {
            order = new PickUpOrder();
        }

        order.setUser(user);
        order.setOrderNumber(orderNumberGenerator.generateNextOrderNumber());
        order.setOrderTime(LocalDate.now());
        order.setPizzas(pizzas);
        order.setPayType(dto.getPayType());
        if (dto.getStatusStage() != null) order.setStatusStage(dto.getStatusStage());

        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<Long, Long> entry : pizzaCountMap.entrySet()) {
            Pizza pizza = pizzaMap.get(entry.getKey());
            if (pizza != null) {
                BigDecimal pizzaTotal = pizza.getPrice().multiply(BigDecimal.valueOf(entry.getValue()));
                total = total.add(pizzaTotal);
            }
        }
        order.setSumOfTheOrder(total);

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getUserOrdersByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return orderRepository.findByUser(user);
    }

    public Order getOrderByIdForUser(Long id, String email) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
        if (!order.getUser().getEmail().equals(email)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
        }
        return order;
    }

    public String getOrderStatusForUser(Long orderId, String email) {
        return getOrderByIdForUser(orderId, email).getStatusStage().name();
    }

    public Order updateOrderStatus(Long id, Status status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
        order.setStatusStage(status);
        return orderRepository.save(order);
    }

    public List<Order> getOrdersByDate(String dateString) {
        LocalDate date = parseDateString(dateString);
        return orderRepository.findByOrderDate(date);
    }

    public Order getOrderByNumberAndDate(Integer orderNumber, String dateString) {
        LocalDate date = parseDateString(dateString);
        return orderRepository.findByOrderNumberAndOrderDate(orderNumber, date)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        String.format("Заказ с номером %s за дату %s не найден", orderNumber, dateString)
                ));
    }

    private LocalDate parseDateString(String dateString) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            return LocalDate.parse(dateString, formatter);
        } catch (DateTimeParseException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Неверный формат даты. Используйте формат: день.месяц.год (например, 10.12.2024)"
            );
        }
    }

}

