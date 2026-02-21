package com.abcbank.streams.composer.saga.order.delegate.compensation;

import com.abcbank.streams.composer.saga.order.client.NotificationClient;
import com.abcbank.streams.composer.saga.order.entity.WFProcessState;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class CancelNotificationDelegate implements JavaDelegate {

    private final NotificationClient notificationClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public CancelNotificationDelegate(NotificationClient notificationClient) {
        this.notificationClient = notificationClient;
    }

    @Override
    public void execute(DelegateExecution execution) {
        System.out.println("#####CAMUNDA CancelNotificationDelegate START , Workflow instance Id: " + execution.getProcessInstanceId());
        String orderId = (String) execution.getVariable("orderId");
        try {
            System.out.println("The Processing Data: " + execution.getVariable("PROCESS_STATE"));

            String procState = (String) execution.getVariable("PROCESS_STATE");
            WFProcessState procStateObj = mapper.readValue(procState, WFProcessState.class);
            notificationClient.notifyFailureTransaction(orderId, procStateObj);
            System.out.println("#####CAMUNDA CancelNotificationDelegate END , Workflow instance Id: " + execution.getProcessInstanceId());

        }catch (Exception e){
            System.err.println(e);
        }
    }

}