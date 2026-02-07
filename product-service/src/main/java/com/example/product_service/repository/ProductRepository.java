package com.example.product_service.repository;


import com.example.product_service.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Custom method for search/filtering products by category
    List<Product> findByCategoryId(Long categoryId);
}
