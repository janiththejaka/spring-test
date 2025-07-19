package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public ResponseEntity<String> createProduct(@RequestBody String newProduct) {
        Long nextId = productMap.keySet().stream().max(Long::compare).orElse(0L) + 1;
        productMap.put(nextId, newProduct);
        return ResponseEntity.status(HttpStatus.CREATED).body("Created product with ID: " + nextId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id, @RequestBody String updatedProduct) {
        if (!productMap.containsKey(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
        productMap.put(id, updatedProduct);
        return ResponseEntity.ok("Product fully updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        if (!productMap.containsKey(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
        productMap.remove(id);
        return ResponseEntity.ok("Product deleted successfully");
    }

    @PatchMapping("/{id}")
    public ResponseEntity<String> patchProduct(@PathVariable Long id, @RequestBody Map<String, String> updates) {
        if (!productMap.containsKey(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }

        String currentName = productMap.get(id);
        if (updates.containsKey("name")) {
            currentName = updates.get("name"); // Extract and apply only the changed property
        }

        productMap.put(id, currentName);
        return ResponseEntity.ok("Product partially patched successfully");
    }
}
