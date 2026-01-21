package com.example.demo.service;

import com.example.demo.dto.InventoryRequest;
import com.example.demo.dto.InventoryResponse;
import com.example.demo.model.Inventory;
import com.example.demo.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryResponse updateInventory(InventoryRequest request) {
        Inventory inventory = repository.findByProductId(request.getProductId())
                .orElse(Inventory.builder()
                        .productId(request.getProductId())
                        .build());

        inventory.setQuantity(request.getQuantity());
        Inventory saved = repository.save(inventory);

        return InventoryResponse.builder()
                .productId(saved.getProductId())
                .quantity(saved.getQuantity())
                .build();
    }

    public InventoryResponse getInventory(Long productId) {
        return repository.findByProductId(productId)
                .map(inv -> InventoryResponse.builder()
                        .productId(inv.getProductId())
                        .quantity(inv.getQuantity())
                        .build())
                .orElse(null);
    }
}
