package com.abcbank.streams.composer.saga.order.delegate;

import com.abcbank.streams.composer.saga.order.client.NotificationClient;
import com.abcbank.streams.composer.saga.order.entity.WFProcessState;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class NotificationDelegate implements JavaDelegate {

    private final NotificationClient notificationClient;
    private final ObjectMapper mapper = new ObjectMapper();


    public NotificationDelegate(NotificationClient notificationClient) {
        this.notificationClient = notificationClient;
    }

    @Override
    public void execute(DelegateExecution execution) {
        System.out.println("#####CAMUNDA NotificationDelegate START , Workflow instance Id: " + execution.getProcessInstanceId());
        try {
            String orderId = (String) execution.getVariable("orderId");
            String strState = (String) execution.getVariable("PROCESS_STATE");
            WFProcessState procStateObj = mapper.readValue(strState, WFProcessState.class);
            notificationClient.notifySuccess(orderId, procStateObj);
            System.out.println("#####CAMUNDA NotificationDelegate END , Workflow instance Id: " + execution.getProcessInstanceId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
