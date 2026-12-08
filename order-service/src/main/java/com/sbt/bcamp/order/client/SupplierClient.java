package com.sbt.bcamp.order.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class SupplierClient {

    private final RestClient restClient;

    public SupplierClient(RestClient.Builder builder, 
                          @Value("${supplier.service.url}") String supplierServiceUrl) {
        this.restClient = builder
                .baseUrl(supplierServiceUrl)
                .build();
    }

    @CircuitBreaker(name = "supplierService", fallbackMethod = "fallbackStockCheck")
    @Retry(name = "supplierService")
    public StockCheckResponse checkStock(Long goodId, int quantity) {
        return restClient.get()
                .uri("/api/suppliers/goods/{id}/check-stock?quantity={quantity}", goodId, quantity)
                .retrieve()
                .body(StockCheckResponse.class);
    }

    // Fallback Method
    public StockCheckResponse fallbackStockCheck(Long goodId, int quantity, Throwable t) {
        System.err.println("Supplier Service is DOWN! Fallback triggered. Reason: " + t.getMessage());
        return new StockCheckResponse(false); 
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StockCheckResponse {
        private boolean available;
    }
}
