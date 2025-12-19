package com.example.spring_app3.repository;

import com.example.spring_app3.model.Ingredient;
import com.example.spring_app3.model.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PizzaRepository extends JpaRepository<Pizza, Long> {

    List<Pizza> findAllByIngredients(Ingredient ingredient);
}
