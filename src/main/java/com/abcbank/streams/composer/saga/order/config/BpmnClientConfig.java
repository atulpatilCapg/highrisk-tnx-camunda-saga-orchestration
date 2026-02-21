package com.abcbank.streams.composer.saga.order.config;

import org.camunda.bpm.client.ExternalTaskClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures the Camunda External Task Client for subscribing
 * to service tasks defined in the BPMN model.
 */
@Configuration
public class BpmnClientConfig {

    @Value("${camunda.client.base-url:http://localhost:8080/engine-rest}")
    private String camundaRestUrl;

    @Value("${camunda.client.worker-id:order-worker}")
    private String workerId;

    @Value("${camunda.client.max-tasks:5}")
    private int maxTasks;

    @Value("${camunda.client.lock-duration:200000}")
    private long lockDuration;

    @Value("${camunda.client.async-response-timeout:10000}")
    private long asyncResponseTimeout;

    @Bean
    public ExternalTaskClient externalTaskClient() {
        return ExternalTaskClient.create()
                .baseUrl(camundaRestUrl)
                .workerId(workerId)
                .maxTasks(maxTasks)
                .lockDuration(lockDuration)
                .asyncResponseTimeout(asyncResponseTimeout)
                .build();
    }
}
