package com.deloitte.exception;

/**
 * Thrown when booking cancellation fails due to system errors.
 */
public class BookingCancellationException extends RuntimeException {
    
    public BookingCancellationException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public BookingCancellationException(String message) {
        super(message);
    }
}
