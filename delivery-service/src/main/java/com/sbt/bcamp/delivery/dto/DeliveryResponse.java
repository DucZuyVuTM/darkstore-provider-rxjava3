package com.sbt.bcamp.delivery.dto;

import com.sbt.bcamp.delivery.entity.DeliveryStatus;
import com.sbt.bcamp.delivery.entity.Delivery;

import java.time.LocalDateTime;

public record DeliveryResponse(
        Integer id,
        Integer orderId,
        LocalDateTime deliveryDatetime,
        DeliveryStatus status,
        String instanceId
) {
    public static DeliveryResponse from(Delivery delivery, String instanceId) {
        return new DeliveryResponse(
                delivery.getId(),
                delivery.getOrderId(),
                delivery.getDeliveryDatetime(),
                delivery.getStatus(),
                instanceId
        );
    }
}
