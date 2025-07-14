package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    // Simple mock database using a Map
    private final Map<Long, String> productMap = new HashMap<>();

    public ProductController() {
        // Pre-populating some initial sample data
        productMap.put(1L, "Laptop");
        productMap.put(2L, "Smartphone");
    }
}
