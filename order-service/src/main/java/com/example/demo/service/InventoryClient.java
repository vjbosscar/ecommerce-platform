package com.example.demo.service;

import com.example.demo.dto.InventoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class InventoryClient {

    private final WebClient.Builder webClientBuilder;

    public InventoryResponse getStock(Long productId) {
        return webClientBuilder.build()
                .get()
                .uri("http://localhost:8081/api/inventory/{id}", productId)
                .retrieve()
                .bodyToMono(InventoryResponse.class)
                .block();
    }
}
