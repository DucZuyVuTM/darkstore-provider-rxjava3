package com.sbt.bcamp.delivery.dto;

import java.time.LocalDateTime;

public record OrderResponse(
        Integer id,
        Integer darkstoreId,
        String status,
        LocalDateTime createdAt
) {}
