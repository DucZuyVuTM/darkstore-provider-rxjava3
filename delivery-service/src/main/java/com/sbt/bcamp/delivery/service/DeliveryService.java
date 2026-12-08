package com.sbt.bcamp.delivery.service;

import com.sbt.bcamp.delivery.client.OrderClient;
import com.sbt.bcamp.delivery.dto.DeliveryRequest;
import com.sbt.bcamp.delivery.entity.Delivery;
import com.sbt.bcamp.delivery.entity.DeliveryStatus;
import com.sbt.bcamp.delivery.repository.DeliveryRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;
import reactor.core.scheduler.Schedulers;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class DeliveryService {

    private final DeliveryRepository repository;
    private final OrderClient orderClient;

    private final Map<Long, Sinks.Many<DeliveryStatus>> statusSinks = new ConcurrentHashMap<>();

    public DeliveryService(DeliveryRepository repository, OrderClient orderClient) {
        this.repository = repository;
        this.orderClient = orderClient;
    }

    public Flux<Delivery> getAllDeliveries() {
        return Mono.fromCallable(repository::findAll)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable)
                .filter(d -> d.getStatus() != null);
    }

    public Mono<Delivery> getDeliveryById(Long id) {
        return Mono.fromCallable(() -> repository.findById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(opt -> opt.map(Mono::just).orElseGet(Mono::empty))
                .switchIfEmpty(Mono.error(new RuntimeException("Delivery not found")))
                .onErrorResume(e -> e.getMessage().equals("Delivery not found") 
                        ? Mono.error(e) 
                        : Mono.error(new RuntimeException("Database error")));
    }

    public Mono<Delivery> createDelivery(DeliveryRequest request) {
        // Gọi order-service để kiểm tra
        return orderClient.getOrder(request.orderId())
                .switchIfEmpty(Mono.error(new RuntimeException("Order not found")))
                .flatMap(order -> {
                    Delivery delivery = new Delivery();
                    delivery.setOrderId(order.id());
                    delivery.setAddress(request.address());
                    delivery.setDeliveryDateTime(request.deliveryDateTime());
                    delivery.setStatus(DeliveryStatus.CREATED);

                    return Mono.fromCallable(() -> repository.save(delivery))
                            .subscribeOn(Schedulers.boundedElastic());
                })
                .doOnNext(saved -> emitStatus(saved.getId(), saved.getStatus()));
    }

    public Mono<Delivery> updateStatus(Long id, DeliveryStatus newStatus) {
        return Mono.fromCallable(() -> repository.findById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(opt -> opt.map(Mono::just).orElseGet(Mono::empty))
                .switchIfEmpty(Mono.error(
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Delivery not found")))
                .flatMap(delivery -> {
                    delivery.setStatus(newStatus);
                    return Mono.fromCallable(() -> repository.save(delivery))
                            .subscribeOn(Schedulers.boundedElastic());
                })
                .doOnNext(saved -> emitStatus(saved.getId(), saved.getStatus()));
    }

    public Mono<Void> deleteDelivery(Long id) {
        return Mono.fromRunnable(() -> repository.deleteById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .then();
    }

    // === SSE ===
    public Flux<DeliveryStatus> streamStatus(Long id) {
        System.out.println("SSE Client connecting for id: " + id);

        Sinks.Many<DeliveryStatus> sink = statusSinks.computeIfAbsent(id,
                k -> Sinks.many().replay().latest());

        return sink.asFlux()
                .doOnSubscribe(s -> System.out.println("SSE Subscribed for id: " + id))
                .doOnCancel(() -> System.out.println("SSE Cancelled for id: " + id));
    }

    private void emitStatus(Long id, DeliveryStatus status) {
        Sinks.Many<DeliveryStatus> sink = statusSinks.get(id);

        System.out.println("EMIT status=" + status + " for id=" + id + ", sink exists=" + (sink != null));

        if (sink != null) {
            sink.tryEmitNext(status);
        }
    }
}
