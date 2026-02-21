package com.abcbank.streams.composer.saga.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "inventory-service",
            url = "${inventory-service.url}/inventory")
public interface InventoryFeignClient {
    //http://localhost:8091/inventory/{orderId}/reserve
    @PostMapping("/{orderId}/reserve")
    void reserve(@PathVariable String orderId);

    //http://localhost:8091/inventory/{orderId}/release
    @PostMapping("/{orderId}/release")
    void release(@PathVariable String orderId);
}
