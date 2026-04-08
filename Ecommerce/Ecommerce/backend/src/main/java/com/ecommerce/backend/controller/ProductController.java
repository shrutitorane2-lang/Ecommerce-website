package com.ecommerce.backend.controller;

import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // ✅ API: GET /api/products
    // Get all products
    @GetMapping
    public ResponseEntity<?> getAllProducts() {
        List<Product> products = productRepository.findAll();

        Map<String, Object> response = new HashMap<>();
        response.put("products", products);
        response.put("count", products.size());

        return ResponseEntity.ok(response);
    }

    // ✅ API: GET /api/products/{id}
    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found!"));

        return ResponseEntity.ok(product);
    }

    // ✅ API: POST /api/products
    // Add new product (for admin)
    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody Map<String, Object> request) {
        try {
            Product product = new Product();
            product.setName(request.get("name").toString());
            product.setCategory(request.get("category").toString());
            product.setPrice(Double.parseDouble(request.get("price").toString()));
            product.setImage(request.get("image").toString());

            Product saved = productRepository.save(product);

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Product added!");
            response.put("productId", saved.getId());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

}
