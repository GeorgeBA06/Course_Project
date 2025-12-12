

package com.example.spring_app3.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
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

    @Column(name = "order_number")
    private Integer orderNumber;

    @Column()
    private LocalDate orderTime;

    @ManyToMany
    private List<Pizza> pizzas;

    @Enumerated(EnumType.STRING)
    private PayType payType;

    @Enumerated(EnumType.STRING)
    private Status statusStage = Status.ISBEINGCOOKED;

    private BigDecimal sumOfTheOrder;


}

