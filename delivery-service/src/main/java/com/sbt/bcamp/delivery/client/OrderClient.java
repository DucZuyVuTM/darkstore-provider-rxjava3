package com.sbt.bcamp.delivery.client;

import com.sbt.bcamp.delivery.dto.OrderResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OrderClient {

    private final RestClient restClient;

    public OrderClient(@Value("${order.service.url:http://order-service:8081}") String orderServiceUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(orderServiceUrl)
                .build();
    }

    public OrderResponse getOrderById(Integer orderId) {
        return restClient.get()
                .uri("/api/orders/{id}", orderId)
                .retrieve()
                .body(OrderResponse.class);
    }

    public boolean orderExists(Integer orderId) {
        try {
            restClient.get()
                    .uri("/api/orders/{id}", orderId)
                    .retrieve()
                    .toBodilessEntity();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
