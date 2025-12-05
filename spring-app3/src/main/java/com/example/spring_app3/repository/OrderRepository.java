package com.example.spring_app3.repository;

import com.example.spring_app3.model.Order;
import com.example.spring_app3.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
    List<Order> findAllByOrderByIdDesc();
}
