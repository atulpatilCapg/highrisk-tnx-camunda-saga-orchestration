package com.abcbank.streams.composer.saga.order.delegate;

import com.abcbank.streams.composer.saga.order.client.PaymentClient;
import com.abcbank.streams.composer.saga.order.entity.WFProcessState;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class PaymentDelegate implements JavaDelegate {

    private final PaymentClient paymentClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public PaymentDelegate(PaymentClient paymentClient) {
        this.paymentClient = paymentClient;
    }

    @Override
    public void execute(DelegateExecution execution) {
        String orderId = (String) execution.getVariable("orderId");

        try {
            paymentClient.charge(orderId);
            String strState = (String) execution.getVariable("PROCESS_STATE");
            WFProcessState processState = mapper.readValue(strState, WFProcessState.class);
            processState.appendStateData("Payment Charged for Order: " + orderId);
            execution.setVariable("PROCESS_STATE", mapper.writeValueAsString(processState));
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
