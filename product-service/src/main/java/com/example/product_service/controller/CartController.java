package com.example.product_service.controller;

import com.example.product_service.model.CartItem;
import com.example.product_service.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cart") // This keeps "/cart" because Gateway strips "/api/products"
// Final Path = /api/products/cart/...
public class CartController {

    @Autowired
    private CartService cartService;

    // URL: http://localhost:8080/api/products/cart/add
    @PostMapping("/add")
    public String addToCart(@RequestParam Long userId, @RequestParam Long productId, @RequestParam Integer quantity) {
        return cartService.addToCart(userId, productId, quantity);
    }

    // URL: http://localhost:8080/api/products/cart/{userId}
    @GetMapping("/{userId}")
    public List<CartItem> getCart(@PathVariable Long userId) {
        return cartService.getCartItems(userId);
    }

    // URL: http://localhost:8080/api/products/cart/remove/{id}
    @DeleteMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id) {
        return cartService.removeFromCart(id);
    }
}