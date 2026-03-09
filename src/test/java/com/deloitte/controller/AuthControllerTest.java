package com.deloitte.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.deloitte.dto.LoginDTO;
import com.deloitte.dto.SignupDTO;
import com.deloitte.model.User;
import com.deloitte.service.UserService;
import com.deloitte.util.AppConstants;

import jakarta.servlet.http.HttpSession;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private Model model;

    @Mock
    private HttpSession session;

    @Mock
    private BindingResult bindingResult;
    
    @Mock
    private RedirectAttributes redirectAttributes;

    @InjectMocks
    private AuthController authController;

    private SignupDTO signupDTO;
    private LoginDTO loginDTO;
    private User testUser;

    @BeforeEach
    void setUp() {
        // Setup test data
        signupDTO = new SignupDTO();
        signupDTO.setEmail("test@example.com");
        signupDTO.setPassword("password123");
        signupDTO.setConfirmPassword("password123");
        signupDTO.setRole("USER");

        loginDTO = new LoginDTO();
        loginDTO.setEmail("test@example.com");
        loginDTO.setPassword("password123");

        testUser = new User();
        testUser.setUserId(1L);
        testUser.setEmail("test@example.com");
        testUser.setPassword("hashedPassword");
        testUser.setRole("USER");
    }

    // ==================== SIGNUP TESTS (✅ UPDATED) ====================

    @Test
    void testShowSignupPage() {
        String viewName = authController.showSignupPage(model);
        
        assertEquals(AppConstants.VIEW_SIGNUP, viewName);
        verify(model).addAttribute(eq("signupDTO"), any(SignupDTO.class));
    }

    @Test
    void testHandleSignup_Success() {
        // Arrange
        when(bindingResult.hasErrors()).thenReturn(false);
        when(userService.register(
            signupDTO.getEmail(), 
            signupDTO.getPassword(), 
            signupDTO.getRole()
        )).thenReturn(testUser);

        // Act - ✅ UPDATED: Added redirectAttributes parameter
        String viewName = authController.handleSignup(
            signupDTO, 
            bindingResult, 
            redirectAttributes,  // ✅ ADDED
            model
        );

        // Assert - ✅ UPDATED: Now expects redirect instead of view
        assertEquals(AppConstants.REDIRECT_LOGIN, viewName);
        verify(userService).register(signupDTO.getEmail(), signupDTO.getPassword(), signupDTO.getRole());
        // ✅ UPDATED: Success message now goes to redirectAttributes, not model
        verify(redirectAttributes).addFlashAttribute(
            AppConstants.ATTR_SUCCESS_MESSAGE, 
            AppConstants.MSG_SIGNUP_SUCCESS
        );
    }

    @Test
    void testHandleSignup_ValidationErrors() {
        // Arrange
        when(bindingResult.hasErrors()).thenReturn(true);

        // Act - ✅ UPDATED: Added redirectAttributes parameter
        String viewName = authController.handleSignup(
            signupDTO, 
            bindingResult, 
            redirectAttributes,  // ✅ ADDED
            model
        );

        // Assert
        assertEquals(AppConstants.VIEW_SIGNUP, viewName);
        verify(userService, never()).register(anyString(), anyString(), anyString());
    }

    @Test
    void testHandleSignup_PasswordMismatch() {
        // Arrange
        signupDTO.setConfirmPassword("differentPassword");
        when(bindingResult.hasErrors()).thenReturn(false);

        // Act - ✅ UPDATED: Added redirectAttributes parameter
        String viewName = authController.handleSignup(
            signupDTO, 
            bindingResult, 
            redirectAttributes,  // ✅ ADDED
            model
        );

        // Assert
        assertEquals(AppConstants.VIEW_SIGNUP, viewName);
        verify(model).addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_PASSWORDS_DO_NOT_MATCH);
        verify(userService, never()).register(anyString(), anyString(), anyString());
    }

    @Test
    void testHandleSignup_PasswordTooShort() {
        // Arrange
        signupDTO.setPassword("12345");
        signupDTO.setConfirmPassword("12345");
        when(bindingResult.hasErrors()).thenReturn(false);

        // Act - ✅ UPDATED: Added redirectAttributes parameter
        String viewName = authController.handleSignup(
            signupDTO, 
            bindingResult, 
            redirectAttributes,  // ✅ ADDED
            model
        );

        // Assert
        assertEquals(AppConstants.VIEW_SIGNUP, viewName);
        verify(model).addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_PASSWORD_TOO_SHORT);
        verify(userService, never()).register(anyString(), anyString(), anyString());
    }

    // ==================== LOGIN TESTS ====================

    @Test
    void testShowLoginPage() {
        String viewName = authController.showLoginPage(model);
        
        assertEquals(AppConstants.VIEW_LOGIN, viewName);
        verify(model).addAttribute(eq("loginDTO"), any(LoginDTO.class));
    }

    @Test
    void testHandleLogin_Success_UserRole() {
        // Arrange
        when(bindingResult.hasErrors()).thenReturn(false);
        when(userService.authenticate(loginDTO.getEmail(), loginDTO.getPassword()))
            .thenReturn(Optional.of(testUser));

        // Act
        String viewName = authController.handleLogin(
            loginDTO, 
            bindingResult,
            session, 
            model
        );

        // Assert
        assertEquals(AppConstants.REDIRECT_USER_DASHBOARD, viewName);
        verify(session).setAttribute(AppConstants.SESSION_LOGGED_IN_USER, testUser);
        verify(session).setAttribute(AppConstants.SESSION_USER_ID, testUser.getUserId());
        verify(session).setAttribute(AppConstants.SESSION_USER_ROLE, testUser.getRole());
    }

    @Test
    void testHandleLogin_Success_AdminRole() {
        // Arrange
        testUser.setRole("ADMIN");
        loginDTO.setEmail("admin@example.com");
        
        when(bindingResult.hasErrors()).thenReturn(false);
        when(userService.authenticate(loginDTO.getEmail(), loginDTO.getPassword()))
            .thenReturn(Optional.of(testUser));

        // Act
        String viewName = authController.handleLogin(
            loginDTO,
            bindingResult,
            session, 
            model
        );

        // Assert
        assertEquals(AppConstants.REDIRECT_ADMIN_DASHBOARD, viewName);
        verify(session).setAttribute(AppConstants.SESSION_LOGGED_IN_USER, testUser);
    }

    @Test
    void testHandleLogin_ValidationErrors() {
        // Arrange
        when(bindingResult.hasErrors()).thenReturn(true);

        // Act
        String viewName = authController.handleLogin(
            loginDTO,
            bindingResult,
            session, 
            model
        );

        // Assert
        assertEquals(AppConstants.VIEW_LOGIN, viewName);
        verify(userService, never()).authenticate(anyString(), anyString());
        verify(session, never()).setAttribute(anyString(), any());
    }

    @Test
    void testHandleLogin_InvalidCredentials() {
        // Arrange
        loginDTO.setPassword("wrongpassword");
        
        when(bindingResult.hasErrors()).thenReturn(false);
        when(userService.authenticate(loginDTO.getEmail(), loginDTO.getPassword()))
            .thenReturn(Optional.empty());

        // Act
        String viewName = authController.handleLogin(
            loginDTO,
            bindingResult,
            session, 
            model
        );

        // Assert
        assertEquals(AppConstants.VIEW_LOGIN, viewName);
        verify(model).addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_INVALID_CREDENTIALS);
        verify(session, never()).setAttribute(anyString(), any());
    }

    // ==================== LOGOUT TESTS ====================

    @Test
    void testHandleLogout() {
        // Act
        String viewName = authController.handleLogout(session, redirectAttributes);

        // Assert
        assertEquals("redirect:/login", viewName);
        verify(session).invalidate();
        verify(redirectAttributes).addFlashAttribute(
            AppConstants.ATTR_SUCCESS_MESSAGE, 
            AppConstants.MSG_LOGOUT_SUCCESS
        );
    }
}
