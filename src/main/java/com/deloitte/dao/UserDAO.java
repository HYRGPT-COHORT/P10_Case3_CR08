package com.deloitte.dao;

import java.util.List;
import java.util.Optional;

import com.deloitte.model.User;

public interface UserDAO {
    
    /**
     * Find user by email
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Find user by ID
     */
    Optional<User> findById(Long userId);
    
    /**
     * Get all users (for admin)
     */
    List<User> findAll();
    
    /**
     * Save new user (returns generated ID)
     */
    Long save(User user);
    
    /**
     * Update existing user
     */
    int update(User user);
    
    /**
     * Delete user by ID
     */
    int deleteById(Long userId);
    
    /**
     * Check if email already exists
     */
    boolean existsByEmail(String email);
}
