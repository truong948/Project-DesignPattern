package com.example.phone_shop.service;

import com.example.phone_shop.domain.User;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Service
public class SimpleLoginService {
    
    private User currentUser = null;
    private Map<String, User> users = new HashMap<>();
    
    public SimpleLoginService() {
        // Initialize demo users
        User demoUser = new User();
        demoUser.setId(1L);
        demoUser.setUsername("demo");
        demoUser.setPassword("demo123"); // In real app, this would be hashed
        demoUser.setEmail("demo@example.com");
        demoUser.setRole(User.UserRole.USER);
        demoUser.setCreatedAt(Instant.now());
        users.put("demo", demoUser);
        
        User adminUser = new User();
        adminUser.setId(2L);
        adminUser.setUsername("admin");
        adminUser.setPassword("admin123"); // In real app, this would be hashed
        adminUser.setEmail("admin@example.com");
        adminUser.setRole(User.UserRole.ADMIN);
        adminUser.setCreatedAt(Instant.now());
        users.put("admin", adminUser);
    }
    
    public boolean authenticate(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            return true;
        }
        return false;
    }
    
    public void logout() {
        currentUser = null;
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
    
    public boolean isLoggedIn() {
        return currentUser != null;
    }
    
    public boolean isAdmin() {
        return currentUser != null && currentUser.getRole() == User.UserRole.ADMIN;
    }
}
