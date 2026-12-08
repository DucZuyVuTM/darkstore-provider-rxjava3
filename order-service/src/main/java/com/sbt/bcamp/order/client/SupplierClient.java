package com.sbt.bcamp.order.client;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class SupplierClient {

    private final RestClient restClient;

    public SupplierClient(@Value("${supplier.service.url}") String supplierServiceUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(supplierServiceUrl)
                .build();
    }

    public StockCheckResponse checkStock(Long goodId, int quantity) {
        return restClient.get()
                .uri("/api/suppliers/goods/{id}/check-stock?quantity={quantity}", goodId, quantity)
                .retrieve()
                .body(StockCheckResponse.class);
    }

    @Data
    public static class StockCheckResponse {
        private boolean available;
    }
}
