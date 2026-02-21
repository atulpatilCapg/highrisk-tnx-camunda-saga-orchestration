package com.abcbank.streams.composer.saga.extapi.proxy.notification;

public interface NotificationService {
    void notifySuccess(String orderId, WFProcessState processState);
    void notifyFailureTransaction(String orderId, WFProcessState processState);
}
