package com.sbt.bcamp.delivery.service;

import com.sbt.bcamp.delivery.entity.Delivery;
import com.sbt.bcamp.delivery.entity.DeliveryStatus;
import com.sbt.bcamp.delivery.repository.DeliveryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaConsumerService {

    private final DeliveryRepository deliveryRepository;

    @KafkaListener(topics = "order-created-topic", groupId = "delivery-group")
    public void consumeOrderCreated(String message) {
        System.out.println("Received event: " + message);

        Long orderId = Long.parseLong(message.split(":")[1]);

        boolean exists = deliveryRepository.existsByOrderId(orderId);
        if (exists) {
            System.out.println("Delivery for orderId " + orderId + " already exists. Skipping...");
            return;
        }

        // Create new Delivery
        Delivery delivery = new Delivery();
        delivery.setOrderId(orderId);
        delivery.setAddress("Auto-generated address");
        delivery.setStatus(DeliveryStatus.CREATED);
        
        deliveryRepository.save(delivery);
        System.out.println("Created Delivery for orderId " + orderId);
    }
}
