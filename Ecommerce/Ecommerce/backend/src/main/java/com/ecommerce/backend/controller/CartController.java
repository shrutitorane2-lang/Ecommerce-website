package com.ecommerce.backend.controller;

import com.ecommerce.backend.entity.Cart;
import com.ecommerce.backend.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "*")  // Allow requests from frontend
public class CartController {

    @Autowired
    private CartService cartService;

    // ✅ API: POST /api/cart/add
    // Add product to user's cart (EACH USER HAS SEPARATE CART!)
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.parseLong(request.get("userId").toString());
            Long productId = Long.parseLong(request.get("productId").toString());
            Integer quantity = Integer.parseInt(request.get("quantity").toString());

            // Validate
            if (quantity <= 0) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Quantity must be greater than 0"));
            }

            Cart cart = cartService.addToCart(userId, productId, quantity);

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Added to cart!");
            response.put("cartId", cart.getId());
            response.put("quantity", cart.getQuantity());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ✅ API: GET /api/cart/{userId}
    // Get all products in user's cart
    @GetMapping("/{userId}")
    public ResponseEntity<?> getCart(@PathVariable Long userId) {
        try {
            List<Cart> cartItems = cartService.getCart(userId);

            // Calculate total price
            Double totalPrice = cartItems.stream()
                    .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                    .sum();

            Map<String, Object> response = new HashMap<>();
            response.put("cartItems", cartItems);
            response.put("totalPrice", totalPrice);
            response.put("itemCount", cartItems.size());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ✅ API: DELETE /api/cart/{userId}/{productId}
    // Remove product from user's cart
    @DeleteMapping("/{userId}/{productId}")
    public ResponseEntity<?> removeFromCart(
            @PathVariable Long userId,
            @PathVariable Long productId) {
        try {
            cartService.removeFromCart(userId, productId);

            Map<String, String> response = new HashMap<>();
            response.put("message", "Product removed from cart!");

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ✅ API: PUT /api/cart/update
    // Update quantity of product in cart
    @PutMapping("/update")
    public ResponseEntity<?> updateCartItem(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.parseLong(request.get("userId").toString());
            Long productId = Long.parseLong(request.get("productId").toString());
            Integer quantity = Integer.parseInt(request.get("quantity").toString());

            Cart cart = cartService.updateCartItem(userId, productId, quantity);

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Cart updated!");
            if (cart != null) {
                response.put("quantity", cart.getQuantity());
            }

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ✅ API: DELETE /api/cart/clear/{userId}
    // Clear entire cart on logout
    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<?> clearCart(@PathVariable Long userId) {
        try {
            cartService.clearCart(userId);

            Map<String, String> response = new HashMap<>();
            response.put("message", "Cart cleared!");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

}
