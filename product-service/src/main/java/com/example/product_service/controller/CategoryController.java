package com.example.product_service.controller;

import com.example.product_service.model.Category;
import com.example.product_service.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService service;

    @PostMapping("/add")
    public Category addCategory(@RequestBody Category category) {
        return service.addCategory(category);
    }

    @GetMapping("/all")
    public List<Category> getAllCategories() {
        return service.getAllCategories();
    }
}