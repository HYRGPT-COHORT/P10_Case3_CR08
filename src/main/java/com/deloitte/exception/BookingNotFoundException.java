package com.deloitte.exception;

/**
 * Thrown when a booking cannot be found by its ID.
 */
public class BookingNotFoundException extends RuntimeException {
    
    public BookingNotFoundException(Long bookingId) {
        super("Booking not found with ID: " + bookingId);
    }
}
