package com.example.product_service.service;

import com.example.product_service.model.CartItem;
import com.example.product_service.model.Product;
import com.example.product_service.repository.CartRepository;
import com.example.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public String addToCart(Long userId, Long productId, Integer quantity) {

        // 1. VALIDATION: Check if User exists using RestTemplate (Calls Admin Service)
        String userUrl = "http://ADMIN-SERVICE/users/" + userId;
        try {
            // We just check if it returns a 200 OK and a valid object, we don't need the full User data here
            Object user = restTemplate.getForObject(userUrl, Object.class);
            if (user == null) {
                return "Failed: User ID " + userId + " does not exist.";
            }
        } catch (Exception e) {
            return "Failed: Could not verify User. Admin Service may be down.";
        }

        // 2. VALIDATION: Check if Product exists (Local Repository Call)
        Product product = productRepository.findById(productId)
                .orElse(null);

        if (product == null) {
            return "Failed: Product not found.";
        }

        // 3. LOGIC: Add or Update Cart
        CartItem item = cartRepository.findByUserIdAndProductId(userId, productId).orElse(new CartItem());

        if (item.getId() == null) {
            // It's a new item
            item.setUserId(userId);
            item.setProductId(productId);
            item.setProductName(product.getName());
            item.setPrice(product.getPrice());
            item.setQuantity(quantity);
        } else {
            // It's an existing item, just add quantity
            item.setQuantity(item.getQuantity() + quantity);
        }

        // Recalculate Subtotal
        item.setSubTotal(item.getPrice() * item.getQuantity());

        cartRepository.save(item);
        return "Item added to cart successfully";
    }

    @Override
    public List<CartItem> getCartItems(Long userId) {
        return cartRepository.findByUserId(userId);
    }

    @Override
    public String removeFromCart(Long cartId) {
        cartRepository.deleteById(cartId);
        return "Item removed from cart";
    }
}