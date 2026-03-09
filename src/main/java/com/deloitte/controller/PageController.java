package com.deloitte.controller;

import com.deloitte.dao.PassengerDAO;
import com.deloitte.model.Booking;
import com.deloitte.model.Passenger;
import com.deloitte.model.User;
import com.deloitte.service.BookingService;
import com.deloitte.util.AppConstants;  // ✅ ADD THIS IMPORT

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
@RequestMapping("/")
public class PageController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private PassengerDAO passengerDAO;  // ← Changed from PassengerService to PassengerDAO
    
    private String formatDate(LocalDate date) {
        if (date == null) return "";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        return date.format(formatter);
    }

    // Landing
    @GetMapping({"/", "/home"})
    public String home() {
        return AppConstants.VIEW_HOME;   
    }

    // User dashboard - NOW WITH REAL STATS!
    @GetMapping("/user/dashboard")
    public String userDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute(AppConstants.SESSION_LOGGED_IN_USER);   
        
        if (user == null) {
            return AppConstants.REDIRECT_LOGIN;   
        }
        
        // Fetch all bookings for this user
        List<Booking> allBookings = bookingService.findByUserId(user.getUserId());
        
        // Calculate stats
        int totalBookings = allBookings.size();
        int upcomingTrips = 0;
        int completedTrips = 0;
        List<Booking> upcomingBookingsList = new java.util.ArrayList<>();
        
        // Get current date for comparison
        java.time.LocalDate today = java.time.LocalDate.now();
        
        for (Booking booking : allBookings) {
            // ✅ FIX: Only count CONFIRMED bookings
            if (booking.getJourneyDate() != null && AppConstants.STATUS_CONFIRMED.equals(booking.getStatus())) {   
                java.time.LocalDate journeyDate = booking.getJourneyDate();
                
                if (journeyDate.isAfter(today) || journeyDate.isEqual(today)) {
                    upcomingTrips++;
                    upcomingBookingsList.add(booking);
                } else {
                    completedTrips++;
                }
            }
        }
        
        // Sort upcoming bookings by journey date (earliest first)
        upcomingBookingsList.sort((b1, b2) -> b1.getJourneyDate().compareTo(b2.getJourneyDate()));
        
        // Add data to model
        model.addAttribute(AppConstants.ATTR_USER, user);   
        model.addAttribute(AppConstants.ATTR_TOTAL_BOOKINGS, totalBookings);   
        model.addAttribute(AppConstants.ATTR_UPCOMING_TRIPS, upcomingTrips);   
        model.addAttribute(AppConstants.ATTR_COMPLETED_TRIPS, completedTrips);   
        model.addAttribute(AppConstants.ATTR_UPCOMING_BOOKINGS, upcomingBookingsList);   
        
        return AppConstants.VIEW_USER_DASHBOARD;   
    }

    @GetMapping("/booking/passenger")
    public String addPassenger() {
        return AppConstants.VIEW_ADD_PASSENGER;   
    }

    @GetMapping("/booking/confirmation")
    public String bookingConfirmation() {
        return AppConstants.VIEW_BOOKING_CONFIRMATION;   
    }

    // My Bookings - NOW WITH DATA!
    @GetMapping("/user/bookings")
    public String myBookings(HttpSession session, Model model) {
        User user = (User) session.getAttribute(AppConstants.SESSION_LOGGED_IN_USER);   
        
        if (user == null) {
            return AppConstants.REDIRECT_LOGIN;   
        }
        
        // Fetch bookings for this user
        List<Booking> bookings = bookingService.findByUserId(user.getUserId());
        model.addAttribute(AppConstants.ATTR_BOOKINGS, bookings);   
        
        return AppConstants.VIEW_MY_BOOKINGS;   
    }

    // View Tickets - NOW WITH DATA!
    @GetMapping("/user/tickets")
    public String viewTickets(@RequestParam("bookingId") Long bookingId, 
                              HttpSession session, Model model) {
        User user = (User) session.getAttribute(AppConstants.SESSION_LOGGED_IN_USER);   
        
        if (user == null) {
            return AppConstants.REDIRECT_LOGIN;   
        }
        
        // Fetch booking details
        Booking booking = bookingService.findById(bookingId);
        
        // Fetch passengers/tickets for this booking (using DAO directly)
        List<Passenger> passengers = passengerDAO.findByBookingId(bookingId);
        
        model.addAttribute(AppConstants.ATTR_BOOKING, booking);   
        model.addAttribute(AppConstants.ATTR_PASSENGERS, passengers);   
        
        return AppConstants.VIEW_VIEW_TICKETS;   
    }
}
