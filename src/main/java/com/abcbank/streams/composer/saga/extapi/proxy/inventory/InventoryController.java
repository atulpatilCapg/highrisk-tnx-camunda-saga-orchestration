package com.abcbank.streams.composer.saga.extapi.proxy.inventory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory-api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    @Autowired
    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    //   TEMP commented to trigger the compensation flow
    // POST http://localhost:8091/inventory/{orderId}/reserve
    @PostMapping("/{orderId}/reserve")
    public void reserve(@PathVariable String orderId) {
        inventoryService.reserve(orderId);
    }



    // POST http://localhost:8091/inventory/{orderId}/release
    @PostMapping("/{orderId}/release")
    public void release(@PathVariable String orderId) {
        inventoryService.release(orderId);
    }
}
