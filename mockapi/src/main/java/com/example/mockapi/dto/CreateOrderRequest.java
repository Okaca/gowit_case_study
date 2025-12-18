package com.example.mockapi.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class CreateOrderRequest {

    @NotNull(message = "userId is required")
    private Integer userId;

    @NotNull(message = "addressId is required")
    private Integer addressId;

    @NotNull(message = "productDetails is required")
    @Valid
    private ProductDetails productDetails;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getAddressId() {
        return addressId;
    }

    public void setAddressId(Integer addressId) {
        this.addressId = addressId;
    }

    public ProductDetails getProductDetails() {
        return productDetails;
    }

    public void setProductDetails(ProductDetails productDetails) {
        this.productDetails = productDetails;
    }
}
