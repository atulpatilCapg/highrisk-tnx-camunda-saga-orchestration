package com.abcbank.streams.composer.saga.order.client;
// PaymentClient.java

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

 @FeignClient(name = "payment-service",
        url = "${payment-service.url}")
public interface PaymentClient {

    /**
     * Charge the customer for an order.
     */
    @PostMapping("/payments/{orderId}/charge")
    void charge(@PathVariable("orderId") String orderId);

    /**
     * Refund a previously charged order.
     */
    @PostMapping("/payments/{orderId}/refund")
    void refund(@PathVariable("orderId") String orderId);
}
