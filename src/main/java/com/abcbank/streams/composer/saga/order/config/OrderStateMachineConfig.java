package com.abcbank.streams.composer.saga.order.config;

import com.abcbank.streams.composer.saga.order.entity.OrderEvent;
import com.abcbank.streams.composer.saga.order.entity.OrderState;
import org.springframework.context.annotation.Configuration;
import org.springframework.statemachine.config.EnableStateMachineFactory;
import org.springframework.statemachine.config.StateMachineConfigurerAdapter;
import org.springframework.statemachine.config.builders.StateMachineStateConfigurer;
import org.springframework.statemachine.config.builders.StateMachineTransitionConfigurer;

import java.util.EnumSet;

@Configuration
@EnableStateMachineFactory
public class OrderStateMachineConfig
        extends StateMachineConfigurerAdapter<OrderState, OrderEvent> {

    @Override
    public void configure(StateMachineStateConfigurer<OrderState, OrderEvent> states)
            throws Exception {
        states.withStates()
                .initial(OrderState.CREATED)
                .states(EnumSet.allOf(OrderState.class));
    }

    @Override
    public void configure(StateMachineTransitionConfigurer<OrderState, OrderEvent> trans)
            throws Exception {
        trans
                .withExternal().source(OrderState.CREATED).target(OrderState.INVENTORY_RESERVED)
                .event(OrderEvent.INVENTORY_OK)
                .and()
                .withExternal().source(OrderState.INVENTORY_RESERVED).target(OrderState.PAYMENT_COMPLETED)
                .event(OrderEvent.PAYMENT_OK)
                .and()
                .withExternal().source(OrderState.PAYMENT_COMPLETED).target(OrderState.SHIPPED)
                .event(OrderEvent.SHIPMENT_OK)
                .and()
                .withExternal().source(OrderState.SHIPPED).target(OrderState.COMPLETED)
                .event(OrderEvent.COMPLETE_ORDER)
                .and()
                .withExternal().source(OrderState.CREATED).target(OrderState.CANCELLING)
                .event(OrderEvent.FAILURE)
                .and()
                .withExternal().source(OrderState.CANCELLING).target(OrderState.CANCELLED)
                .event(OrderEvent.COMPENSATION_DONE);
    }
}
