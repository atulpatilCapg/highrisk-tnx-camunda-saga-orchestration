package com.abcbank.streams.composer.saga.order.repository;

 import com.abcbank.streams.composer.saga.order.entity.Order;

public interface OrderRepository{
        //extends JpaRepository<Order, String> {
    Order save(Order order);
}
