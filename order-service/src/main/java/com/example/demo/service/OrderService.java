package com.example.demo.service;

import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;
import com.example.demo.model.Order;
import com.example.demo.model.OrderStatus;
import com.example.demo.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;
    private final ProductClient productClient;
    private final InventoryClient inventoryClient;

    public OrderResponse placeOrder(OrderRequest request) {

        var product = productClient.getProduct(request.getProductId());
        var stock = inventoryClient.getStock(request.getProductId());

        if (stock == null || stock.getQuantity() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        BigDecimal total = product.getPrice()
                .multiply(BigDecimal.valueOf(request.getQuantity()));

        Order order = Order.builder()
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .totalPrice(total)
                .status(OrderStatus.CONFIRMED)
                .createdAt(LocalDateTime.now())
                .build();

        Order saved = repository.save(order);

        return OrderResponse.builder()
                .id(saved.getId())
                .productId(saved.getProductId())
                .quantity(saved.getQuantity())
                .totalPrice(saved.getTotalPrice())
                .status(saved.getStatus().name())
                .build();
    }

    public List<OrderResponse> getAll() { 
        return repository.findAll().stream() .map(o -> 
        OrderResponse.builder() .id(o.getId()) .productId(o.getProductId()) .quantity(o.getQuantity()) 
        .totalPrice(o.getTotalPrice()) .status(o.getStatus().name()) .build()) .toList(); 
    }
}
