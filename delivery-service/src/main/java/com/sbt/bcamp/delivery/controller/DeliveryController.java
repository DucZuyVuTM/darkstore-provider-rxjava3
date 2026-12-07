package com.sbt.bcamp.delivery.controller;

import com.sbt.bcamp.delivery.dto.DeliveryRequest;
import com.sbt.bcamp.delivery.dto.DeliveryResponse;
import com.sbt.bcamp.delivery.entity.Delivery;
import com.sbt.bcamp.delivery.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    @GetMapping
    public ResponseEntity<List<Delivery>> getAllDeliveries() {
        return ResponseEntity.ok(deliveryService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Delivery> getDeliveryById(@PathVariable Integer id) {
        return ResponseEntity.ok(deliveryService.findById(id));
    }

    @GetMapping("/by-order/{orderId}")
    public ResponseEntity<List<Delivery>> getDeliveriesByOrderId(@PathVariable Integer orderId) {
        return ResponseEntity.ok(deliveryService.findByOrderId(orderId));
    }

    @PostMapping
    public ResponseEntity<Delivery> createDelivery(@RequestBody DeliveryRequest request) {
        Delivery delivery = new Delivery();
        delivery.setId(request.id());
        delivery.setOrderId(request.orderId());
        delivery.setDeliveryDatetime(request.deliveryDatetime());
        delivery.setStatus(request.status());
        Delivery created = deliveryService.create(delivery);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Delivery> updateDelivery(@PathVariable Integer id,
                                                   @RequestBody DeliveryRequest request) {
        Delivery delivery = new Delivery();
        delivery.setId(id);
        delivery.setOrderId(request.orderId());
        delivery.setDeliveryDatetime(request.deliveryDatetime());
        delivery.setStatus(request.status());
        return ResponseEntity.ok(deliveryService.update(delivery));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDelivery(@PathVariable Integer id) {
        deliveryService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/health/instance")
    public ResponseEntity<DeliveryResponse> getInstanceInfo() {
        return ResponseEntity.ok(DeliveryResponse.from(
                new Delivery(), deliveryService.getInstanceId()));
    }
}
