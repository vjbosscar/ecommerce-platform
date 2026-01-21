package com.example.demo.service;

import com.example.demo.dto.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class ProductClient {

    private final WebClient.Builder webClientBuilder;

    public ProductResponse getProduct(Long productId) {
        return webClientBuilder.build()
                .get()
                .uri("http://localhost:8080/api/products/{id}", productId)
                .retrieve()
                .bodyToMono(ProductResponse.class)
                .block();
    }
}
