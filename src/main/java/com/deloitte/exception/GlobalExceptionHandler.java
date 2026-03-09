package com.deloitte.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.deloitte.exception.UserAlreadyExistsException;
import com.deloitte.exception.FlightNotFoundException;
import com.deloitte.util.AppConstants;

/**
 * GlobalExceptionHandler - Milestone 6: Centralized Exception Handling.
 *
 * Intercepts exceptions thrown from any @Controller in the application
 * and routes them to the error.jsp view with a meaningful message.
 *
 * This avoids duplicating try-catch blocks across controllers and ensures
 * a consistent error experience for the user.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // ============================================================
    // Flight Not Found
    // ============================================================

    /**
     * Handles cases where a flight ID does not exist in the database.
     * Triggered from FlightServiceImpl / FlightController.
     */
    @ExceptionHandler(FlightNotFoundException.class)
    public String handleFlightNotFound(FlightNotFoundException ex, Model model) {
        logger.error("Flight not found: {}", ex.getMessage());
        model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, ex.getMessage());
        return AppConstants.VIEW_ERROR;
    }

    // ============================================================
    // Booking Errors
    // ============================================================

    /**
     * Handles booking failures such as insufficient seats or
     * attempting to cancel an already-cancelled booking.
     */
    

    // ============================================================
    // Duplicate User Registration
    // ============================================================

    /**
     * Handles signup attempts with an already-registered email.
     * Redirects back to the signup view with an inline error message.
     */
    @ExceptionHandler(UserAlreadyExistsException.class)
    public String handleUserAlreadyExists(UserAlreadyExistsException ex, Model model) {
        logger.warn("Registration attempt with existing email: {}", ex.getMessage());
        model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_EMAIL_ALREADY_EXISTS);
        model.addAttribute("signupDTO", new com.deloitte.dto.SignupDTO()); // ← ADD THIS LINE
        return AppConstants.VIEW_SIGNUP;
    }

    // ============================================================
    // Illegal Argument (validation failures passed as exceptions)
    // ============================================================

    /**
     * Catches IllegalArgumentException — typically thrown for
     * bad input that passed controller-level validation.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgument(IllegalArgumentException ex, Model model) {
        logger.warn("Illegal argument: {}", ex.getMessage());
        model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, ex.getMessage());
        return AppConstants.VIEW_ERROR;
    }

    // ============================================================
    // Catch-All Fallback
    // ============================================================

    /**
     * Fallback handler for any unhandled RuntimeException or
     * unexpected Exception. Logs the full stack trace for debugging.
     */
    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception ex, Model model) {
        logger.error("Unexpected error occurred: {}", ex.getMessage(), ex);
        model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_GENERIC);
        return AppConstants.VIEW_ERROR;
    }
}
