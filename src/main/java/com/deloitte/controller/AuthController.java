package com.deloitte.controller;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.deloitte.dto.LoginDTO;
import com.deloitte.dto.SignupDTO;
import com.deloitte.model.User;
import com.deloitte.service.UserService;
import com.deloitte.util.AppConstants;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

/**
 * AuthController - Handles user signup, login, and logout flows.
 * ✅ NOW USES DTOs FOR ALL OPERATIONS
 */
@Controller
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // ==================== SIGNUP ====================

    @GetMapping("/signup")
    public String showSignupPage(Model model) {
        model.addAttribute("signupDTO", new SignupDTO());
        return AppConstants.VIEW_SIGNUP;
    }

    /**
     * Uses SignupDTO with validation
     */
    @PostMapping("/signup")
    public String handleSignup(
            @Valid @ModelAttribute("signupDTO") SignupDTO signupDTO,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,  // ✅ ADDED
            Model model) {

        // Check for validation errors
        if (bindingResult.hasErrors()) {
            return AppConstants.VIEW_SIGNUP;
        }

        // Validate password match
        if (!signupDTO.getPassword().equals(signupDTO.getConfirmPassword())) {
            model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_PASSWORDS_DO_NOT_MATCH);
            return AppConstants.VIEW_SIGNUP;
        }

        // Validate minimum password length
        if (signupDTO.getPassword().length() < AppConstants.MIN_PASSWORD_LENGTH) {
            model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_PASSWORD_TOO_SHORT);
            return AppConstants.VIEW_SIGNUP;
        }

        // Register user
        User user = userService.register(
            signupDTO.getEmail(), 
            signupDTO.getPassword(), 
            signupDTO.getRole()
        );

        logger.info("New user registered: {} with role: {}", user.getEmail(), user.getRole());
        
        // ✅ FIXED: Use redirectAttributes and redirect to login
        redirectAttributes.addFlashAttribute(AppConstants.ATTR_SUCCESS_MESSAGE, AppConstants.MSG_SIGNUP_SUCCESS);
        return AppConstants.REDIRECT_LOGIN;  // ✅ CHANGED from VIEW_LOGIN
    }

    // ==================== LOGIN ====================

    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("loginDTO", new LoginDTO());
        return AppConstants.VIEW_LOGIN;
    }

    /**
     * Uses LoginDTO with validation
     */
    @PostMapping("/login")
    public String handleLogin(
            @Valid @ModelAttribute("loginDTO") LoginDTO loginDTO,
            BindingResult bindingResult,
            HttpSession session,
            Model model) {

        // Check for validation errors
        if (bindingResult.hasErrors()) {
            return AppConstants.VIEW_LOGIN;
        }

        Optional<User> userOpt = userService.authenticate(
            loginDTO.getEmail(), 
            loginDTO.getPassword()
        );

        if (!userOpt.isPresent()) {
            model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_INVALID_CREDENTIALS);
            return AppConstants.VIEW_LOGIN;
        }

        User user = userOpt.get();

        // Establish session attributes
        session.setAttribute(AppConstants.SESSION_LOGGED_IN_USER, user);
        session.setAttribute(AppConstants.SESSION_USER_ID, user.getUserId());
        session.setAttribute(AppConstants.SESSION_USER_ROLE, user.getRole());

        logger.info("✅ User logged in: {} | Role: {}", user.getEmail(), user.getRole());

        // ✅ CHECK FOR REDIRECT URL (where they were trying to go before login)
        String redirectAfterLogin = (String) session.getAttribute("redirectAfterLogin");
        
        logger.info("🔍 Checking for redirect URL: {}", redirectAfterLogin);
        
        if (redirectAfterLogin != null && !redirectAfterLogin.isEmpty()) {
            // Clear the redirect URL from session
            session.removeAttribute("redirectAfterLogin");
            
            logger.info("🎯 Redirecting user to original destination: {}", redirectAfterLogin);
            
            // Remove context path if present to avoid duplication
            String contextPath = "/FlightManagementSystem";
            if (redirectAfterLogin.startsWith(contextPath)) {
                redirectAfterLogin = redirectAfterLogin.substring(contextPath.length());
            }
            
            logger.info("🚀 Final redirect URL: {}", redirectAfterLogin);
            
            return "redirect:" + redirectAfterLogin;
        }

        logger.info("📍 No redirect URL found, going to dashboard");

        // No redirect URL - route to appropriate dashboard based on role
        if (user.isAdmin()) {
            return AppConstants.REDIRECT_ADMIN_DASHBOARD;
        } else {
            return AppConstants.REDIRECT_USER_DASHBOARD;
        }
    }

    // ==================== LOGOUT ====================

    /**
     * Now redirects to /login GET handler instead of returning view directly
     * This ensures loginDTO is properly added to the model
     */
    @GetMapping("/logout")
    public String handleLogout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute(AppConstants.ATTR_SUCCESS_MESSAGE, AppConstants.MSG_LOGOUT_SUCCESS);
        return AppConstants.REDIRECT_LOGIN;
    }
}
