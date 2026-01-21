package com.example.demo.dto;

import lombok.Data;

@Data
public class InventoryResponse { 
    private Long productId; 
    private Integer quantity;
}