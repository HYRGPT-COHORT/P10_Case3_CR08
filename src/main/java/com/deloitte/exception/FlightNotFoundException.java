package com.deloitte.exception;

/**
 * Thrown when a requested flight cannot be found in the database.
 */
public class FlightNotFoundException extends RuntimeException {

    public FlightNotFoundException(Long flightId) {
        super("Flight not found with ID: " + flightId);
    }

    public FlightNotFoundException(String message) {
        super(message);
    }
}
