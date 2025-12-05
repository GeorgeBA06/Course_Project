

package com.example.spring_app3.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Entity(name = "order_data")
@Inheritance(strategy = InheritanceType.JOINED)
@Data
public abstract class Order {
    @Id
    @GeneratedValue
    private Long id;


    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToMany
    private List<Pizza> pizzas;

    @Enumerated(EnumType.STRING)
    private PayType payType;

    @Enumerated(EnumType.STRING)
    private Status statusStage = Status.ISBEINGCOOKED;

    private BigDecimal sumOfTheOrder;


}

