package com.sbt.bcamp.order.dto;

import com.sbt.bcamp.order.entity.OrderStatus;

import java.time.LocalDateTime;

public record OrderRequest(
        Integer id,
        Integer darkstoreId,
        OrderStatus status,
        LocalDateTime createdAt,
        Long goodId,
        Integer quantity
) {}
