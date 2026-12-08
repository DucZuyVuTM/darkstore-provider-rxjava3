package com.sbt.bcamp.delivery.client;

import com.sbt.bcamp.delivery.dto.OrderResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.time.Duration;

@Component
public class OrderClient {
    private final WebClient webClient;

    public OrderClient(WebClient.Builder builder, @Value("${order.service.url}") String url) {
        this.webClient = builder.baseUrl(url).build();
    }

    public Mono<OrderResponse> getOrder(Long orderId) {
        return webClient.get()
                .uri("/api/orders/{id}", orderId)
                .retrieve()
                .bodyToMono(OrderResponse.class)
                .timeout(Duration.ofSeconds(3))
                .onErrorResume(e -> Mono.empty());
    }
}
