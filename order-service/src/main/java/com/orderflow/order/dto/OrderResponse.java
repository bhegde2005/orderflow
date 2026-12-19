package com.orderflow.order.dto;

import com.orderflow.order.domain.Order;
import com.orderflow.order.domain.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderResponse(
        UUID id,
        String customerId,
        OrderStatus status,
        BigDecimal totalAmount,
        Long version,
        Instant createdAt,
        Instant updatedAt,
        List<ItemResponse> items) {

    public record ItemResponse(String productId, int quantity, BigDecimal unitPrice) {
    }

    public static OrderResponse from(Order o) {
        return new OrderResponse(
                o.getId(),
                o.getCustomerId(),
                o.getStatus(),
                o.getTotalAmount(),
                o.getVersion(),
                o.getCreatedAt(),
                o.getUpdatedAt(),
                o.getItems().stream()
                        .map(i -> new ItemResponse(i.getProductId(), i.getQuantity(), i.getUnitPrice()))
                        .toList());
    }
}