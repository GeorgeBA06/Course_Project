    package com.example.spring_app3.model;

    import jakarta.persistence.Entity;
    import lombok.Data;
    import lombok.EqualsAndHashCode;

    @EqualsAndHashCode(callSuper = true)
    @Entity
    @Data
    public class PickUpOrder extends Order {

    }
