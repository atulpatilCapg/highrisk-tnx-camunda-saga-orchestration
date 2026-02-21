package com.abcbank.streams.composer.saga;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
@EnableFeignClients(basePackages = "com.abcbank.streams.composer.saga.order.client")
public class OrderSAGAServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderSAGAServiceApplication.class, args);
    }
}
