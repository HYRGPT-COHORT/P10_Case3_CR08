package com.deloitte.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import com.deloitte.dao.UserDAO;
import com.deloitte.exception.UserAlreadyExistsException;
import com.deloitte.model.User;
import com.deloitte.service.impl.UserServiceImpl;
import com.deloitte.util.AppConstants;
import com.deloitte.util.PasswordUtil;

/**
 * Unit tests for UserServiceImpl.
 *
 * Tests cover the two key functionalities required by Milestone 7:
 *   - register()     → Signup logic
 *   - authenticate() → Login logic
 *
 * Uses Mockito to isolate UserServiceImpl from UserDAO and PasswordUtil,
 * ensuring tests are fast and do not touch the database.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserDAO userDAO;

    @InjectMocks
    private UserServiceImpl userService;

    private User mockUser;

    @BeforeEach
    void setUp() {
        mockUser = new User();
        mockUser.setUserId(1L);
        mockUser.setEmail("test@example.com");
        mockUser.setPassword("$2a$10$hashedpassword"); // BCrypt hash placeholder
        mockUser.setRole(AppConstants.ROLE_USER);
    }

    // ================================================================
    // REGISTER (Signup) Tests
    // ================================================================

    @Test
    @DisplayName("Register: should create user when email is new")
    void register_ShouldReturnUser_WhenEmailIsNew() {
        // Arrange
        when(userDAO.existsByEmail("new@example.com")).thenReturn(false);
        when(userDAO.save(any(User.class))).thenReturn(1L);

        try (MockedStatic<PasswordUtil> mockedUtil = mockStatic(PasswordUtil.class)) {
            mockedUtil.when(() -> PasswordUtil.hashPassword("password123"))
                      .thenReturn("$2a$10$hashedpassword");

            // Act
            User result = userService.register("new@example.com", "password123", AppConstants.ROLE_USER);

            // Assert
            assertNotNull(result);
            assertEquals("new@example.com", result.getEmail());
            assertEquals(AppConstants.ROLE_USER, result.getRole());
            assertEquals(1L, result.getUserId());
            verify(userDAO, times(1)).save(any(User.class));
        }
    }

    @Test
    @DisplayName("Register: should throw UserAlreadyExistsException when email exists")
    void register_ShouldThrowException_WhenEmailAlreadyExists() {
        // Arrange
        when(userDAO.existsByEmail("test@example.com")).thenReturn(true);

        // Act & Assert
        assertThrows(UserAlreadyExistsException.class, () ->
            userService.register("test@example.com", "password123", AppConstants.ROLE_USER)
        );

        // Verify save was never called
        verify(userDAO, never()).save(any(User.class));
    }

    @Test
    @DisplayName("Register: should hash password before saving")
    void register_ShouldHashPassword_BeforeSaving() {
        // Arrange
        when(userDAO.existsByEmail(anyString())).thenReturn(false);
        when(userDAO.save(any(User.class))).thenReturn(2L);

        try (MockedStatic<PasswordUtil> mockedUtil = mockStatic(PasswordUtil.class)) {
            mockedUtil.when(() -> PasswordUtil.hashPassword("plaintext"))
                      .thenReturn("$2a$10$somehashedvalue");

            // Act
            User result = userService.register("user@example.com", "plaintext", AppConstants.ROLE_USER);

            // Assert — stored password must NOT be the plain text
            assertNotEquals("plaintext", result.getPassword());
            assertEquals("$2a$10$somehashedvalue", result.getPassword());
        }
    }

    @Test
    @DisplayName("Register: admin role should be persisted correctly")
    void register_ShouldPersistAdminRole_WhenRoleIsAdmin() {
        // Arrange
        when(userDAO.existsByEmail(anyString())).thenReturn(false);
        when(userDAO.save(any(User.class))).thenReturn(3L);

        try (MockedStatic<PasswordUtil> mockedUtil = mockStatic(PasswordUtil.class)) {
            mockedUtil.when(() -> PasswordUtil.hashPassword(anyString()))
                      .thenReturn("$2a$10$hash");

            // Act
            User result = userService.register("admin@example.com", "adminpass", AppConstants.ROLE_ADMIN);

            // Assert
            assertEquals(AppConstants.ROLE_ADMIN, result.getRole());
        }
    }

    // ================================================================
    // AUTHENTICATE (Login) Tests
    // ================================================================

    @Test
    @DisplayName("Authenticate: should return user when credentials are correct")
    void authenticate_ShouldReturnUser_WhenCredentialsAreValid() {
        // Arrange
        when(userDAO.findByEmail("test@example.com")).thenReturn(Optional.of(mockUser));

        try (MockedStatic<PasswordUtil> mockedUtil = mockStatic(PasswordUtil.class)) {
            mockedUtil.when(() -> PasswordUtil.verifyPassword("password123", mockUser.getPassword()))
                      .thenReturn(true);

            // Act
            Optional<User> result = userService.authenticate("test@example.com", "password123");

            // Assert
            assertTrue(result.isPresent());
            assertEquals("test@example.com", result.get().getEmail());
        }
    }

    @Test
    @DisplayName("Authenticate: should return empty when email not found")
    void authenticate_ShouldReturnEmpty_WhenEmailNotFound() {
        // Arrange
        when(userDAO.findByEmail("unknown@example.com")).thenReturn(Optional.empty());

        // Act
        Optional<User> result = userService.authenticate("unknown@example.com", "anypassword");

        // Assert
        assertFalse(result.isPresent());
        // PasswordUtil should never be called if user doesn't exist
        verifyNoMoreInteractions(userDAO);
    }

    @Test
    @DisplayName("Authenticate: should return empty when password is wrong")
    void authenticate_ShouldReturnEmpty_WhenPasswordIsWrong() {
        // Arrange
        when(userDAO.findByEmail("test@example.com")).thenReturn(Optional.of(mockUser));

        try (MockedStatic<PasswordUtil> mockedUtil = mockStatic(PasswordUtil.class)) {
            mockedUtil.when(() -> PasswordUtil.verifyPassword("wrongpassword", mockUser.getPassword()))
                      .thenReturn(false);

            // Act
            Optional<User> result = userService.authenticate("test@example.com", "wrongpassword");

            // Assert
            assertFalse(result.isPresent());
        }
    }
}
