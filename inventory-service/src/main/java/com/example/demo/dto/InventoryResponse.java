package com.example.demo.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InventoryResponse {
    private Long productId;
    private Integer quantity;
}
