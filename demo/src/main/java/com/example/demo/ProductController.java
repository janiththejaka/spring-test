package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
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

    @GetMapping
    public Collection<String> getAllProducts() {
        return productMap.values();
    }

    // 2. GET BY ID: Retrieve a specific item by its path ID
    @GetMapping("/{id}")
    public ResponseEntity<String> getProductById(@PathVariable Long id) {
        if (!productMap.containsKey(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
        return ResponseEntity.ok(productMap.get(id));
    }
}
