
package com.example.spring_app3.service;

import com.example.spring_app3.dto.PizzaDTO;
import com.example.spring_app3.model.Order;
import com.example.spring_app3.model.Status;
import com.example.spring_app3.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final OrderRepository orderRepository;
    private final com.example.spring_app3.service.PizzaService pizzaService;
    private final com.example.spring_app3.repository.PizzaRepository pizzaRepository;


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


}

