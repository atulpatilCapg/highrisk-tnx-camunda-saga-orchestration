package com.abcbank.streams.composer.saga.order.entity;

public enum OrderState {
    CREATED,
    INVENTORY_RESERVED,
    PAYMENT_COMPLETED,
    SHIPPED,
    COMPLETED,
    CANCELLING,
    CANCELLED
}
