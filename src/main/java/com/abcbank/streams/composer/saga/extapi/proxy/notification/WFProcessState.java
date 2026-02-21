package com.abcbank.streams.composer.saga.extapi.proxy.notification;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.LinkedList;
import java.util.Objects;

@Data
@NoArgsConstructor
public class WFProcessState {
    private String orderId;
    private LinkedList<String> stateData;
    public void appendStateData(String state) {
        if (Objects.isNull(stateData)) {
            stateData = new LinkedList<>();
        }
        stateData.add(state);
    }
    /**
     * Append multiple state entries in one go.
     */
    public void appendStateData(Collection<String> states) {
        if (Objects.isNull(stateData)) {
            stateData = new LinkedList<>();
        }
        stateData.addAll(states);
    }
}
