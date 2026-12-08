package com.sbt.bcamp.gateway.config;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Configuration
public class TraceConfig {

    @Bean
    public GlobalFilter requestIdFilter() {
        return (exchange, chain) -> {
            String requestId = exchange.getRequest().getHeaders().getFirst("X-Request-ID");
            if (requestId == null) {
                requestId = UUID.randomUUID().toString();
            }
            exchange.getRequest().mutate().header("X-Request-ID", requestId).build();
            // Thêm vào response header để client biết
            exchange.getResponse().getHeaders().add("X-Request-ID", requestId);
            return chain.filter(exchange);
        };
    }
}
