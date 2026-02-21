package com.abcbank.streams.composer.saga.extapi.proxy.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment-api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // POST http://localhost:8092/payments/{orderId}/charge
    @PostMapping("/{orderId}/charge")
    public void charge(@PathVariable("orderId") String orderId) {
        paymentService.charge(orderId);
    }

    // POST http://localhost:8092/payments/{orderId}/refund
    @PostMapping("/{orderId}/refund")
    public void refund(@PathVariable("orderId") String orderId) {
        paymentService.refund(orderId);
    }
}
