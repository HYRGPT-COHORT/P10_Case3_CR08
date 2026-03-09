package com.deloitte.service.impl;

import com.deloitte.dao.BookingDAO;
import com.deloitte.dao.PassengerDAO;
import com.deloitte.exception.BookingNotFoundException;
import com.deloitte.exception.FlightNotFoundException;
import com.deloitte.exception.InsufficientSeatsException;
import com.deloitte.dao.FlightDAO;
import com.deloitte.model.Booking;
import com.deloitte.model.Passenger;
import com.deloitte.service.BookingService;
import com.deloitte.util.AppConstants;
import com.deloitte.model.Flight;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingDAO bookingDAO;

    @Autowired
    private PassengerDAO passengerDAO;

    @Autowired
    private FlightDAO flightDAO;

    @Override
    public Booking createBooking(Booking booking, List<Passenger> passengers) {
        try {
            // Get flight to check availability and update seats
            Flight flight = flightDAO.getFlightById(booking.getFlight().getId());
            
            if (flight == null) {
                throw new FlightNotFoundException(AppConstants.ERROR_FLIGHT_NOT_FOUND);  // ✅ CHANGED
            }
            
            // Check if enough seats available
            if (flight.getAvailable_seats() < booking.getNumberOfPassengers()) {
                throw new InsufficientSeatsException(
                    flight.getId(), 
                    booking.getNumberOfPassengers(), 
                    flight.getAvailable_seats()
                );
            }
            // Save the booking
            Booking savedBooking = bookingDAO.save(booking);
            
            // Save passengers and link to booking
            for (Passenger passenger : passengers) {
                passenger.setBooking(savedBooking);
                passengerDAO.save(passenger);
            }
            
            // Update available seats
            int newAvailableSeats = flight.getAvailable_seats() - booking.getNumberOfPassengers();
            flightDAO.updateAvailableSeats(flight.getId(), newAvailableSeats);
            
            return savedBooking;
            
        } catch (Exception e) {
            throw new RuntimeException(AppConstants.ERROR_BOOKING_CREATE + e.getMessage(), e);  // ✅ CHANGED
        }
    }

    @Override
    public Booking getBookingById(Long bookingId) {
        return bookingDAO.findById(bookingId);
    }

    @Override
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingDAO.findByUserId(userId);
    }

    @Override
    public void cancelBooking(Long bookingId) {
        try {
            Booking booking = bookingDAO.findById(bookingId);
            
            if (booking == null) {
                throw new BookingNotFoundException(bookingId);
            }
            
            // Update booking status
            booking.setStatus(AppConstants.STATUS_CANCELLED);  // ✅ CHANGED
            bookingDAO.updateStatus(bookingId, AppConstants.STATUS_CANCELLED);  // ✅ CHANGED
            
            // Update all tickets/passengers for this booking to CANCELLED
            List<Passenger> passengers = passengerDAO.findByBookingId(bookingId);
            for (Passenger passenger : passengers) {
                passengerDAO.updateStatus(passenger.getId(), AppConstants.STATUS_CANCELLED);  // ✅ ALREADY GOOD
            }
            
            // Restore available seats
            Flight freshFlight = flightDAO.getFlightById(booking.getFlightId());
            int newAvailableSeats = freshFlight.getAvailable_seats() + booking.getNumberOfPassengers();
            flightDAO.updateAvailableSeats(freshFlight.getId(), newAvailableSeats);
            
        } catch (Exception e) {
            throw new RuntimeException(AppConstants.ERROR_BOOKING_CANCEL + e.getMessage(), e);  // ✅ CHANGED
        }
    }

    @Override
    public List<Passenger> getPassengersByBookingId(Long bookingId) {
        return passengerDAO.findByBookingId(bookingId);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingDAO.findAll();
    }
    
    @Override
    public Booking findById(Long bookingId) {
        return bookingDAO.findById(bookingId);
    }

    @Override
    public List<Booking> findByUserId(Long userId) {
        return bookingDAO.findByUserId(userId);
    }
}
