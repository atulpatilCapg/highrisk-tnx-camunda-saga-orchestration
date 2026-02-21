package com.abcbank.streams.composer.saga.order.delegate.compensation;

import com.abcbank.streams.composer.saga.order.client.ShippingClient;
import com.abcbank.streams.composer.saga.order.entity.WFProcessState;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class CancelShipmentDelegate implements JavaDelegate {

    private final ShippingClient shippingClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public CancelShipmentDelegate(ShippingClient shippingClient) {
        this.shippingClient = shippingClient;
    }

    @Override
    public void execute(DelegateExecution execution) {
        String orderId = (String) execution.getVariable("orderId");
        System.out.println("#####CAMUNDA CancelShipmentDelegate START , Workflow instance Id: " + execution.getProcessInstanceId());


        try {
            shippingClient.cancel(orderId);
            String strState = (String) execution.getVariable("PROCESS_STATE");
            WFProcessState processState = mapper.readValue(strState, WFProcessState.class);
            processState.appendStateData("###COMPENSATION 3 : in Cancel Shipment for Order: " + orderId);
            execution.setVariable("PROCESS_STATE", mapper.writeValueAsString(processState));
            System.out.println("#####CAMUNDA CancelShipmentDelegate END , Workflow instance Id: " + execution.getProcessInstanceId());

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
