package com.abcbank.streams.composer.saga.extapi.proxy.payment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentServiceImpl.class);

    @Override
    public void charge(String orderId) {
        // Dummy implementation: simulate payment charge
        logger.info("@@@@Charging payment for order {}", orderId);
    }

    @Override
    public void refund(String orderId) {
        // Dummy implementation: simulate payment refund
        logger.info("@@@@ COMPENSATION: Refunding payment for order {}", orderId);
    }
}
