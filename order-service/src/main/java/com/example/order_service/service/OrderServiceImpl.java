package com.example.order_service.service;

import com.example.order_service.dto.ProductDTO;
import com.example.order_service.model.Order;
import com.example.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public String placeOrder(Long userId, Long productId, Integer quantity) {

        String url = "http://PRODUCT-SERVICE/" + productId;
        ProductDTO product;

        try {
            product = restTemplate.getForObject(url, ProductDTO.class);
        } catch (Exception e) {
            return "Order Failed: Product Service is currently unavailable.";
        }

        if (product == null) {
            return "Order Failed: Product not found.";
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setProductId(productId);
        order.setProductName(product.getName());
        order.setQuantity(quantity);
        order.setTotalPrice(product.getPrice() * quantity);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PLACED");

        orderRepository.save(order);
        return "Order placed successfully! Order ID: " + order.getId();
    }

    @Override
    public List<Order> getUserOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}
