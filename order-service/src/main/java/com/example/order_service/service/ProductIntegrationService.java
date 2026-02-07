package com.example.order_service.service;

import com.example.order_service.dto.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProductIntegrationService {

    @Autowired
    private RestTemplate restTemplate;

    public ProductDTO getProductById(Long id) {
        // Use the SERVICE NAME from Eureka, not localhost:8082
        String url = "http://PRODUCT-SERVICE/products/" + id;

        // Make the GET call
        return restTemplate.getForObject(url, ProductDTO.class);
    }
}
