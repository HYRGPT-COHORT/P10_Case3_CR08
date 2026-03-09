package com.deloitte.interceptor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerInterceptor;

import com.deloitte.util.AppConstants;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * AuthInterceptor - Blocks unauthenticated users from accessing protected pages
 * 
 * Intercepts requests BEFORE they reach the controller and checks if:
 * 1. User is logged in (session contains loggedInUser)
 * 2. If not, redirects to login page with error message
 */
public class AuthInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(AuthInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) 
            throws Exception {
        
        HttpSession session = request.getSession(false);
        
        // Check if user is logged in
        if (session == null || session.getAttribute(AppConstants.SESSION_LOGGED_IN_USER) == null) {
            
            String requestedUrl = request.getRequestURI();
            String queryString = request.getQueryString();  
            
            // Build full URL including query parameters
            String fullUrl = requestedUrl;
            if (queryString != null && !queryString.isEmpty()) {
                fullUrl = requestedUrl + "?" + queryString;  
            }
            
            logger.warn("Unauthorized access attempt to: {}", fullUrl);
            
            // Create session if it doesn't exist
            session = request.getSession(true);
            
            // Store the FULL URL they were trying to access (with parameters!)
            session.setAttribute("redirectAfterLogin", fullUrl);
            
            logger.info("Stored redirect URL: {}", fullUrl);  
            // Set error message
            session.setAttribute(AppConstants.ATTR_ERROR_MESSAGE, "Please login to continue");
            
            // Redirect to login page
            response.sendRedirect(request.getContextPath() + "/login");
            return false; // Block the request
        }
        
        // User is authenticated, allow request to proceed
        return true;
    }
}
