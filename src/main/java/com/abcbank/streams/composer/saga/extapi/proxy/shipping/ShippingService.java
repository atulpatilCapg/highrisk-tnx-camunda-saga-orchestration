package com.abcbank.streams.composer.saga.extapi.proxy.shipping;

public interface ShippingService {
    void ship(String orderId);
    void cancel(String orderId);
}
