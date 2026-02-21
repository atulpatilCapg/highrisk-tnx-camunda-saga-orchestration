package com.abcbank.streams.composer.saga.extapi.proxy.shipping;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/shipping-api/shipping")
public class ShippingController {

    private final ShippingService shippingService;

    @Autowired
    public ShippingController(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    // POST http://localhost:8093/shipping/{orderId}/ship
    @PostMapping("/{orderId}/ship")
    public void ship(@PathVariable("orderId") String orderId) {
        shippingService.ship(orderId);
    }

    // POST http://localhost:8093/shipping/{orderId}/cancel
    @PostMapping("/{orderId}/cancel")
    public void cancel(@PathVariable("orderId") String orderId) {
        shippingService.cancel(orderId);
    }
}
