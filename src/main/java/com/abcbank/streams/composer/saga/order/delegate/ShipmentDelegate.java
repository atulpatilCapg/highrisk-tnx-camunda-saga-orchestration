package com.abcbank.streams.composer.saga.order.delegate;

import com.abcbank.streams.composer.saga.order.client.ShippingClient;
import com.abcbank.streams.composer.saga.order.entity.WFProcessState;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class ShipmentDelegate implements JavaDelegate {

    private final ShippingClient shippingClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public ShipmentDelegate(ShippingClient shippingClient) {
        this.shippingClient = shippingClient;
    }

    @Override
    public void execute(DelegateExecution execution) {
        System.out.println("#####CAMUNDA ShipmentDelegate START , Workflow instance Id: " + execution.getProcessInstanceId());
        String orderId = (String) execution.getVariable("orderId");


        try {
            shippingClient.ship(orderId);
            String strState = (String) execution.getVariable("PROCESS_STATE");
            WFProcessState processState = mapper.readValue(strState, WFProcessState.class);
            processState.appendStateData("Products Shipped for Order: " + orderId);
            execution.setVariable("PROCESS_STATE", mapper.writeValueAsString(processState));
            System.out.println("#####CAMUNDA ShipmentDelegate END , Workflow instance Id: " + execution.getProcessInstanceId());
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
