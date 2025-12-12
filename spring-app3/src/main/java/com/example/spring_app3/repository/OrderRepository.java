package com.example.spring_app3.repository;

import com.example.spring_app3.model.Order;
import com.example.spring_app3.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
    List<Order> findAllByOrderByIdDesc();

    Optional<Order> findByOrderNumber(Integer orderNumber);

    @Query("SELECT o FROM order_data o WHERE o.orderTime = :date")
    List<Order> findByOrderDate(@Param("date") LocalDate date);

    // Поиск заказа по номеру и дате
    @Query("SELECT o FROM order_data o WHERE o.orderNumber = :orderNumber AND o.orderTime = :date")
    Optional<Order> findByOrderNumberAndOrderDate(
            @Param("orderNumber") Integer orderNumber,
            @Param("date") LocalDate date);

    // Изменяем запрос - ищем максимальный числовой номер за сегодня
    @Query("SELECT MAX(o.orderNumber) FROM order_data o WHERE o.orderTime >= :startOfDay AND o.orderTime < :endOfDay")
    Optional<Integer> findMaxOrderNumberForDate(
            @Param("startOfDay") LocalDate startOfDay,
            @Param("endOfDay") LocalDate endOfDay);
}
