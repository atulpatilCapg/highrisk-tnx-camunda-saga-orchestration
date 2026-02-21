package com.abcbank.streams.composer.saga.extapi.proxy.payment;

public interface PaymentService {
    void charge(String orderId);
    void refund(String orderId);
}
