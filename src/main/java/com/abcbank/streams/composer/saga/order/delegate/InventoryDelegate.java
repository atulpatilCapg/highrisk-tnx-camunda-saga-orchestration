package com.abcbank.streams.composer.saga.order.delegate;

import com.abcbank.streams.composer.saga.order.client.InventoryFeignClient;
import com.abcbank.streams.composer.saga.order.entity.WFProcessState;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.RetryableException;
import org.camunda.bpm.engine.delegate.BpmnError;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InventoryDelegate implements JavaDelegate {
    @Autowired private InventoryFeignClient client;
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public void execute(DelegateExecution ctx) {
        WFProcessState processState = new WFProcessState();
        System.out.println("#####CAMUNDA InventoryDelegate START , Workflow instance Id: "+ctx.getProcessInstanceId());
        String orderId = (String) ctx.getVariable("orderId");
        processState.setOrderId(orderId);
        processState.appendStateData("Start:Inventory execute Process for :"+orderId);
        try {

            client.reserve(orderId);
            processState.appendStateData("Inventory Order reserved SUCCESS");
            ctx.setVariable("PROCESS_STATE", mapper.writeValueAsString(processState));
            System.out.println("#####CAMUNDA InventoryDelegate END , Workflow instance Id: "+ctx.getProcessInstanceId());

        } catch (Exception e) {
            if(e instanceof RetryableException) {
                System.err.println("Error in Invetory service call : " + e.getMessage());
            }
            try {
                processState.appendStateData("Error in Invetory service call : " + e.getMessage());
                ctx.setVariable("PROCESS_STATE", mapper.writeValueAsString(processState));
            } catch (JsonProcessingException ex) {
                System.err.println(ex.getMessage());
            }
            throw new BpmnError("InventoryError", e.getMessage());
        }
    }
}
