package com.abcbank.streams.composer.saga.order.controller;

import com.abcbank.streams.composer.saga.order.entity.Order;
import com.abcbank.streams.composer.saga.order.entity.OrderEvent;
import com.abcbank.streams.composer.saga.order.entity.OrderState;
import com.abcbank.streams.composer.saga.order.repository.OrderRepository;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.statemachine.StateMachine;
import org.springframework.statemachine.config.StateMachineFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/saga/orders")
public class OrderController {

    @Autowired private OrderRepository repo;
    @Autowired private StateMachineFactory<OrderState, OrderEvent> factory;
    @Autowired private RuntimeService camunda;

    @PostMapping("/create")
    public ResponseEntity<String> placeOrder(@RequestBody Map<String,Object> payload) {
        Order order = repo.save(new Order(OrderState.CREATED));
        try {
            StateMachine<OrderState, OrderEvent> sm = factory.getStateMachine(order.getId());
            sm.start();
            sm.sendEvent(OrderEvent.INVENTORY_OK);

            ProcessInstance procInst = camunda.startProcessInstanceByKey("orderSaga", Map.of("orderId", order.getId()));

            return ResponseEntity.ok(order.getId());
        } catch (Exception e) {
            // Log the exception details for debugging purposes
            System.err.println("Error processing order: " + e.getMessage());
            // Optionally, log the stack trace or send it to a logging service
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error processing order: " + e.getMessage());
        }

    }
}
