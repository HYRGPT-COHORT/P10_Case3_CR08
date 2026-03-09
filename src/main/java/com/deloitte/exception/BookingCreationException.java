package com.deloitte.exception;

/**
 * Thrown when booking creation fails due to system errors.
 */
public class BookingCreationException extends RuntimeException {
    
    public BookingCreationException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public BookingCreationException(String message) {
        super(message);
    }
}
