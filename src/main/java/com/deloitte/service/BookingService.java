package com.deloitte.service;

import com.deloitte.model.Booking;
import com.deloitte.model.Passenger;
import java.util.List;

public interface BookingService {
    
    /**
     * Create a new booking with passengers
     */
    Booking createBooking(Booking booking, List<Passenger> passengers);
    
    /**
     * Get booking by ID
     */
    Booking getBookingById(Long bookingId);
    
    /**
     * Get all bookings for a user
     */
    List<Booking> getBookingsByUserId(Long userId);
    
    /**
     * Cancel a booking
     */
    void cancelBooking(Long bookingId);
    
    /**
     * Get passengers for a booking
     */
    List<Passenger> getPassengersByBookingId(Long bookingId);
    
    /**
     * Get all bookings (admin)
     */
    List<Booking> getAllBookings();
    
    Booking findById(Long bookingId);
    List<Booking> findByUserId(Long userId);

}
