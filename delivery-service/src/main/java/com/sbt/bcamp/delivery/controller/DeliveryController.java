package com.sbt.bcamp.delivery.controller;

import com.sbt.bcamp.delivery.dto.DeliveryRequest;
import com.sbt.bcamp.delivery.entity.Delivery;
import com.sbt.bcamp.delivery.entity.DeliveryStatus;
import com.sbt.bcamp.delivery.service.DeliveryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService service;

    public DeliveryController(DeliveryService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Delivery> getAll() {
        return service.getAllDeliveries();
    }

    @GetMapping("/{id}")
    public Mono<Delivery> getById(@PathVariable Long id) {
        return service.getDeliveryById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Delivery> create(@RequestBody DeliveryRequest request) {
        return service.createDelivery(request);
    }

    @PutMapping("/{id}/status")
    public Mono<Delivery> updateStatus(@PathVariable Long id, @RequestParam DeliveryStatus status) {
        return service.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.deleteDelivery(id);
    }

    // Endpoint SSE
    @GetMapping(value = "/{id}/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<DeliveryStatus> stream(@PathVariable Long id) {
        return service.streamStatus(id);
    }
}
