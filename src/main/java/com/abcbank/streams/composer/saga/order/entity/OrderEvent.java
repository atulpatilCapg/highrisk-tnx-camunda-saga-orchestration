package com.abcbank.streams.composer.saga.order.entity;

public enum OrderEvent {
    RESERVE_INVENTORY,
    INVENTORY_OK,
    CHARGE_PAYMENT,
    PAYMENT_OK,
    CREATE_SHIPMENT,
    SHIPMENT_OK,
    COMPLETE_ORDER,
    FAILURE,
    COMPENSATION_DONE
}
