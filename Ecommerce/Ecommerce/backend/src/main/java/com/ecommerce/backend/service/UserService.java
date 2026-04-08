package com.ecommerce.backend.service;

import com.ecommerce.backend.entity.User;
import com.ecommerce.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ✅ SIGNUP: Create a new user
    public User signup(String name, String email, String password) {
        // Check if email already exists
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already registered!");
        }

        // Create new user
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        // NOTE: In production, ALWAYS use BCrypt to hash passwords!
        // For now, storing plain text (NOT SECURE - demo only)
        user.setPassword(password);

        return userRepository.save(user);
    }

    // ✅ LOGIN: Verify user credentials
    public User login(String email, String password) {
        Optional<User> user = userRepository.findByEmail(email);

        if (user.isEmpty()) {
            throw new RuntimeException("User not found!");
        }

        // In production, use BCrypt.checkpw(password, user.getPassword())
        if (!user.get().getPassword().equals(password)) {
            throw new RuntimeException("Invalid password!");
        }

        return user.get();
    }

    // Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found!"));
    }

}
