package com.example.product_service.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {
    @Bean
    @LoadBalanced // Allows calling "http://ADMIN-SERVICE"
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
