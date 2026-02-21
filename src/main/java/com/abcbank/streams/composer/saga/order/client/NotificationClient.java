package com.abcbank.streams.composer.saga.order.client;

import com.abcbank.streams.composer.saga.order.entity.WFProcessState;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notification-service",
        url = "${notification-service.url}/notification")
public interface NotificationClient {

    /**
     * Notify customer of successful or failure order processing.
     */
    @PostMapping(
            value    = "/notify/{orderId}"
    )
    void notifySuccess(@PathVariable("orderId") String orderId, @RequestBody WFProcessState procState);

    //call to api : x
     @PostMapping(
             value    = "/failure/{orderId}"
     )
    void notifyFailureTransaction(@PathVariable("orderId")  String orderId,  @RequestBody WFProcessState procState);
}
