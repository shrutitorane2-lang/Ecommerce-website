package com.ecommerce.backend.service;

import com.ecommerce.backend.entity.Cart;
import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.entity.User;
import com.ecommerce.backend.repository.CartRepository;
import com.ecommerce.backend.repository.ProductRepository;
import com.ecommerce.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    // ✅ ADD TO CART: Add product to user's cart
    public Cart addToCart(Long userId, Long productId, Integer quantity) {
        // Verify user exists
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // Verify product exists
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found!"));

        // Check if product already in cart
        Optional<Cart> existingCart = cartRepository.findByUserIdAndProductId(userId, productId);

        if (existingCart.isPresent()) {
            // Update quantity if already in cart
            Cart cart = existingCart.get();
            cart.setQuantity(cart.getQuantity() + quantity);
            return cartRepository.save(cart);
        }

        // Create new cart item
        Cart cart = new Cart();
        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(quantity);

        return cartRepository.save(cart);
    }

    // ✅ GET CART: Retrieve all items in user's cart
    public List<Cart> getCart(Long userId) {
        // Verify user exists
        userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        return cartRepository.findByUserId(userId);
    }

    // ✅ REMOVE FROM CART: Remove specific product from cart
    public void removeFromCart(Long userId, Long productId) {
        Optional<Cart> cart = cartRepository.findByUserIdAndProductId(userId, productId);

        if (cart.isEmpty()) {
            throw new RuntimeException("Item not in cart!");
        }

        cartRepository.delete(cart.get());
    }

    // ✅ CLEAR CART: Clear entire cart for a user (useful on logout)
    public void clearCart(Long userId) {
        cartRepository.deleteByUserId(userId);
    }

    // ✅ UPDATE CART ITEM: Update quantity of a product
    public Cart updateCartItem(Long userId, Long productId, Integer quantity) {
        if (quantity <= 0) {
            removeFromCart(userId, productId);
            return null;
        }

        Optional<Cart> cart = cartRepository.findByUserIdAndProductId(userId, productId);

        if (cart.isEmpty()) {
            throw new RuntimeException("Item not in cart!");
        }

        Cart item = cart.get();
        item.setQuantity(quantity);
        return cartRepository.save(item);
    }

}
