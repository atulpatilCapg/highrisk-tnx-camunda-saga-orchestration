package com.abcbank.streams.composer.saga.order.delegate.compensation;

import com.abcbank.streams.composer.saga.order.client.InventoryFeignClient;
import com.abcbank.streams.composer.saga.order.entity.WFProcessState;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ReleaseInventoryDelegate implements JavaDelegate {

    private final InventoryFeignClient inventoryFeignClient;
    private final ObjectMapper mapper = new ObjectMapper();

    @Autowired
    public ReleaseInventoryDelegate(InventoryFeignClient inventoryFeignClient) {
        this.inventoryFeignClient = inventoryFeignClient;
    }

    @Override
    public void execute(DelegateExecution execution) {
        System.out.println("#####CAMUNDA COMPENSATE ReleaseInventoryDelegate START , Workflow instance Id: "+execution.getProcessInstanceId());
         String orderId = (String) execution.getVariable("orderId");
        try {
            inventoryFeignClient.release(orderId);
            String strState = (String) execution.getVariable("PROCESS_STATE");
            WFProcessState processState = mapper.readValue(strState, WFProcessState.class);
            processState.appendStateData("###COMPENSATION 1: in ReleaseInventoryDelegate , Workflow/Process instance Id: " + execution.getProcessInstanceId());
            execution.setVariable("PROCESS_STATE", mapper.writeValueAsString(processState));
            System.out.println("#####CAMUNDA COMPENSATE ReleaseInventoryDelegate END , Workflow instance Id: "+execution.getProcessInstanceId());

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
