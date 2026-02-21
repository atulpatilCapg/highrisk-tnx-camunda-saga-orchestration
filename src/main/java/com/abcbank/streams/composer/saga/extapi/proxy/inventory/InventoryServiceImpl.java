package com.abcbank.streams.composer.saga.extapi.proxy.inventory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class InventoryServiceImpl implements InventoryService {

    private static final Logger logger = LoggerFactory.getLogger(InventoryServiceImpl.class);

    @Override
    public void reserve(String orderId) {
        // Dummy implementation: simulate inventory reservation
        logger.info("InventoryService: Reserving inventory for order {}", orderId);
    }

    @Override
    public void release(String orderId) {
        // Dummy implementation: simulate inventory release
        logger.info("@@@ COMPENSATION inventory service api : Releasing inventory for order {}", orderId);
    }
}
