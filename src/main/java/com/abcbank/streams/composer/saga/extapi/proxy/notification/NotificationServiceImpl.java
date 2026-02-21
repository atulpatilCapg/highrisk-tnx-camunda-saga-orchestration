package com.abcbank.streams.composer.saga.extapi.proxy.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationServiceImpl.class);

    @Override
    public void notifySuccess(String orderId, WFProcessState processState) {
        // Dummy implementation: simulate success notification
        System.out.println("The Success notification data : "+ processState);
        logger.info("Notifying success for order {}", orderId);
    }

    @Override
    public void notifyFailureTransaction(String orderId, WFProcessState processState) {
        // Dummy implementation: simulate failure notification
        System.out.println("The Failure notification data : "+ processState);
        logger.info("Notifying failure for order {}", orderId);
    }
}
