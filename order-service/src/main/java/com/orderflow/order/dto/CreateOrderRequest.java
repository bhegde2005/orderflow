package com.orderflow.order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;

public record CreateOrderRequest(
        @NotBlank @Size(max = 64) String customerId,
        @NotEmpty  List<@Valid Item> items) {

    public record Item(
            @NotBlank @Size(max = 64) String productId,
            @Min(1) int quantity,
            @NotNull @DecimalMin("0.00") BigDecimal unitPrice) {
    }
}