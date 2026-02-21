package com.abcbank.streams.composer.saga.extapi.proxy.inventory;

public interface InventoryService {
    void reserve(String orderId);
    void release(String orderId);
}
