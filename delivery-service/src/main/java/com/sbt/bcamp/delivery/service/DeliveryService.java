package com.sbt.bcamp.delivery.service;

import com.sbt.bcamp.delivery.client.OrderClient;
import com.sbt.bcamp.delivery.dto.OrderResponse;
import com.sbt.bcamp.delivery.entity.Delivery;
import com.sbt.bcamp.delivery.entity.DeliveryStatus;
import com.sbt.bcamp.delivery.repository.DeliveryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final OrderClient orderClient;

    @Value("${server.instance.id:delivery-service-1}")
    private String instanceId;

    public List<Delivery> findAll() {
        List<Delivery> deliveries = new ArrayList<>();
        deliveryRepository.findAll().forEach(deliveries::add);
        return deliveries;
    }

    public Delivery findById(Integer id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found with id: " + id));
    }

    public List<Delivery> findByOrderId(Integer orderId) {
        return deliveryRepository.findByOrderId(orderId);
    }

    public Delivery create(Delivery delivery) {
        // Validate that the order exists by calling Order Service
        if (!orderClient.orderExists(delivery.getOrderId())) {
            throw new RuntimeException(
                    "Order not found with id: " + delivery.getOrderId() +
                    ". Cannot create delivery for non-existent order.");
        }

        // Fetch order details from Order Service
        try {
            OrderResponse order = orderClient.getOrderById(delivery.getOrderId());
            log.info("Created delivery for order {}: {}", delivery.getOrderId(), order);
        } catch (Exception e) {
            log.warn("Could not fetch order details for order {}: {}", delivery.getOrderId(), e.getMessage());
        }

        if (delivery.getStatus() == null) {
            delivery.setStatus(DeliveryStatus.PENDING);
        }
        if (delivery.getDeliveryDatetime() == null) {
            delivery.setDeliveryDatetime(LocalDateTime.now().plusDays(1));
        }

        return deliveryRepository.save(delivery);
    }

    public Delivery update(Delivery delivery) {
        findById(delivery.getId());
        return deliveryRepository.save(delivery);
    }

    public void delete(Integer id) {
        if (!deliveryRepository.existsById(id)) {
            throw new RuntimeException("Delivery not found with id: " + id);
        }
        deliveryRepository.deleteById(id);
    }

    public String getInstanceId() {
        return instanceId;
    }
}
