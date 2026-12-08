package com.sbt.bcamp.delivery.dto;

import java.time.LocalDateTime;

public record DeliveryRequest(
        Long orderId,
        String address,
        LocalDateTime deliveryDateTime
) {}
