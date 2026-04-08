package com.ecommerce.backend.repository;

import com.ecommerce.backend.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    // Find all cart items for a specific user
    List<Cart> findByUserId(Long userId);
    
    // Find a specific cart item by user and product
    Optional<Cart> findByUserIdAndProductId(Long userId, Long productId);
    
    // Delete all cart items for a user
    void deleteByUserId(Long userId);
}
