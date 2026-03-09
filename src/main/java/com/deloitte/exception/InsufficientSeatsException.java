package com.deloitte.exception;

/**
 * Thrown when a flight doesn't have enough available seats for booking.
 */
public class InsufficientSeatsException extends RuntimeException {
    
    public InsufficientSeatsException(Long flightId, int requested, int available) {
        super(String.format("Flight %d has insufficient seats. Requested: %d, Available: %d", 
                           flightId, requested, available));
    }
}
