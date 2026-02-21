package com.abcbank.streams.composer.saga.extapi.proxy.notification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notification-api/notification")
public class NotificationController {

    private final NotificationService notificationService;

    @Autowired
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // POST http://localhost:8094/notification-api/notification/notify/57d5d6d576
    @PostMapping(value= "/notify/{orderId}",  consumes = MediaType.APPLICATION_JSON_VALUE)
    public void notifySuccess(@PathVariable("orderId") String orderId, @RequestBody WFProcessState processState) {
        notificationService.notifySuccess(orderId, processState);
    }

    // POST http://localhost:8094/notification-api/notification/failure/57d5d6d576
    @PostMapping(
            value    = "/failure/{orderId}",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public void notifyFailureTransaction(@PathVariable("orderId") String orderId,  @RequestBody WFProcessState processState) {
        notificationService.notifyFailureTransaction(orderId, processState);
    }

    @GetMapping("/test")
    public String getData(){
        return "test_data";
    }
}
