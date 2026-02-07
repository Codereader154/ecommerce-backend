package com.example.product_service.service;

import com.example.product_service.model.CartItem;
import java.util.List;

public interface CartService {
    String addToCart(Long userId, Long productId, Integer quantity);
    List<CartItem> getCartItems(Long userId);
    String removeFromCart(Long cartId);
}