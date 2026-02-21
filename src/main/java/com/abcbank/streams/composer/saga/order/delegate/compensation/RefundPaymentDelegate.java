package com.abcbank.streams.composer.saga.order.delegate.compensation;

import com.abcbank.streams.composer.saga.order.client.PaymentClient;
import com.abcbank.streams.composer.saga.order.entity.WFProcessState;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class RefundPaymentDelegate implements JavaDelegate {

    private final PaymentClient paymentClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public RefundPaymentDelegate(PaymentClient paymentClient) {
        this.paymentClient = paymentClient;
    }

    @Override
    public void execute(DelegateExecution execution) {
        String orderId = (String) execution.getVariable("orderId");
        System.out.println("#####CAMUNDA RefundPaymentDelegate START , Workflow instance Id: " + execution.getProcessInstanceId());

        try {
            paymentClient.refund(orderId);
            String strState = (String) execution.getVariable("PROCESS_STATE");
            WFProcessState processState = mapper.readValue(strState, WFProcessState.class);
            processState.appendStateData("###COMPENSATION 2: in Refund Payment for Order: " + orderId);
            execution.setVariable("PROCESS_STATE", mapper.writeValueAsString(processState));
            System.out.println("#####CAMUNDA RefundPaymentDelegate END , Workflow instance Id: " + execution.getProcessInstanceId());
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
