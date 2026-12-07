package com.sbt.bcamp.delivery.dto;

import com.sbt.bcamp.delivery.entity.DeliveryStatus;

import java.time.LocalDateTime;

public record DeliveryRequest(
        Integer id,
        Integer orderId,
        LocalDateTime deliveryDatetime,
        DeliveryStatus status
) {}
