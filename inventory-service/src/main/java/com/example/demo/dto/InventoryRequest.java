package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InventoryRequest {

    @NotNull
    private Long productId;

    @NotNull
    private Integer quantity;
}
