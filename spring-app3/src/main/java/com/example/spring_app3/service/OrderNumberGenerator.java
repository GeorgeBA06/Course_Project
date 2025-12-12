package com.example.spring_app3.service;

import com.example.spring_app3.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class OrderNumberGenerator {

    private final OrderRepository orderRepository;

    @Transactional
    public synchronized Integer generateNextOrderNumber() {
        LocalDate today = LocalDate.now();
        LocalDate startOfDay = LocalDate.from(today.atStartOfDay());
        LocalDate endOfDay = LocalDate.from(today.plusDays(1).atStartOfDay());

        // Находим максимальный номер за сегодня
        Optional<Integer> maxNumber = orderRepository.findMaxOrderNumberForDate(startOfDay, endOfDay);

        if (maxNumber.isPresent()) {
            return maxNumber.get() + 1;  // Продолжаем с последнего номера + 1
        } else {
            return 1;  // Первый заказ за сегодня
        }
    }
}