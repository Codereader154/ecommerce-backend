package com.example.order_service.service;


import com.example.order_service.model.Order;
import java.util.List;

public interface OrderService {
    String placeOrder(Long userId, Long productId, Integer quantity);
    List<Order> getUserOrders(Long userId);
}
