package com.example.spring_app3.dto;

import com.example.spring_app3.model.PayType;
import com.example.spring_app3.model.Pizza;
import com.example.spring_app3.model.Status;
import com.example.spring_app3.model.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderDTO {

    @NotEmpty(message = "Pizza IDs cannot be empty")
    private List<Long> pizzaIds;



    @NotNull(message = "User ID cannot be null")
    private Long userId;

    @NotNull(message = "Payment type cannot be null")
    private PayType payType;

    private Status statusStage = Status.ISBEINGCOOKED;

    private BigDecimal sumOfTheOrder;

    private String deliveryAddress;

    public boolean isDelivery(){
        return deliveryAddress != null && !deliveryAddress.trim().isEmpty();
    }

}
