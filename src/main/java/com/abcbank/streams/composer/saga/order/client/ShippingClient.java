package com.abcbank.streams.composer.saga.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "shipping-service",
        url = "${shipping-service.url}")
public interface ShippingClient {

    /**
     * Create a shipment for the given order.
     */
    @PostMapping("/shipping/{orderId}/ship")
    void ship(@PathVariable("orderId") String orderId);

    /**
     * Cancel an existing shipment.
     */
    @PostMapping("/shipping/{orderId}/cancel")
    void cancel(@PathVariable("orderId") String orderId);
}
