package com.abcbank.streams.composer.saga.extapi.proxy.shipping;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ShippingServiceImpl implements ShippingService {

    private static final Logger logger = LoggerFactory.getLogger(ShippingServiceImpl.class);

    @Override
    public void ship(String orderId) {
        // Dummy implementation: simulate shipment creation
        logger.info("Creating shipment for order {}", orderId);
    }

    @Override
    public void cancel(String orderId) {
        // Dummy implementation: simulate shipment cancellation
        logger.info("Cancelling shipment for order {}", orderId);
    }
}
