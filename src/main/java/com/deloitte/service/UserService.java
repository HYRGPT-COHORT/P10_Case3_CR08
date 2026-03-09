package com.deloitte.service;

import java.util.Optional;

import com.deloitte.model.User;

public interface UserService {
    
    /**
     * Register a new user
     * @return User object with generated ID, or null if email exists
     */
    User register(String email, String password, String role);
    
    /**
     * Authenticate user with email and password
     * @return User object if credentials valid, empty otherwise
     */
    Optional<User> authenticate(String email, String password);
    
    /**
     * Find user by email
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Find user by ID
     */
    Optional<User> findById(Long userId);
    
    /**
     * Check if email already exists
     */
    boolean emailExists(String email);
    
    java.util.List<User> findAll();
}
