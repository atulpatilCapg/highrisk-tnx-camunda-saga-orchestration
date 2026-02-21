package com.abcbank.streams.composer.saga.order.entity;

import lombok.Data;

import java.util.UUID;

//@Entity
@Data
public class Order {
//    @Id
    private String id;
    private OrderState state;

    protected Order() {}

    public Order(OrderState state) {
        this.id = UUID.randomUUID().toString();
        this.state = state;
    }

    public String getId() { return id; }
    public OrderState getState() { return state; }
    public void setState(OrderState state) { this.state = state; }
}
