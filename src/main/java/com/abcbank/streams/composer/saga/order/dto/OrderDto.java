package com.abcbank.streams.composer.saga.order.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 * Data Transfer Object representing an order
 * as it flows through the saga.
 */
public class OrderDto {

    private String orderId;
    private List<String> itemIds;
    private BigDecimal totalAmount;
    private String currency;
    private String customerEmail;
    private String shippingAddress;

    public OrderDto() {
    }

    public OrderDto(String orderId,
                    List<String> itemIds,
                    BigDecimal totalAmount,
                    String currency,
                    String customerEmail,
                    String shippingAddress) {
        this.orderId = orderId;
        this.itemIds = itemIds;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.customerEmail = customerEmail;
        this.shippingAddress = shippingAddress;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public List<String> getItemIds() {
        return itemIds;
    }

    public void setItemIds(List<String> itemIds) {
        this.itemIds = itemIds;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        OrderDto order = (OrderDto) o;
        return Objects.equals(orderId, order.orderId) &&
                Objects.equals(itemIds, order.itemIds) &&
                Objects.equals(totalAmount, order.totalAmount) &&
                Objects.equals(currency, order.currency) &&
                Objects.equals(customerEmail, order.customerEmail) &&
                Objects.equals(shippingAddress, order.shippingAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, itemIds, totalAmount,
                currency, customerEmail, shippingAddress);
    }

    @Override
    public String toString() {
        return "OrderDto{" +
                "orderId='" + orderId + '\'' +
                ", itemIds=" + itemIds +
                ", totalAmount=" + totalAmount +
                ", currency='" + currency + '\'' +
                ", customerEmail='" + customerEmail + '\'' +
                ", shippingAddress='" + shippingAddress + '\'' +
                '}';
    }
}
