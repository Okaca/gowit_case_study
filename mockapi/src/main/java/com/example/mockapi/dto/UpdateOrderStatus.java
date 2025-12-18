package com.example.mockapi.dto;

import com.example.mockapi.model.OrderStatus;

import jakarta.validation.constraints.NotBlank;

public class UpdateOrderStatus {

    @NotBlank(message = "orderId is required")
    private String orderId;

    @NotBlank(message = "status is required")
    private OrderStatus status;

    // Getters and setters
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

}
