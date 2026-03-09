package com.deloitte.controller;

import com.deloitte.dto.BookingFormDTO;
import com.deloitte.dto.PassengerDTO;
import com.deloitte.model.Booking;
import com.deloitte.model.Flight;
import com.deloitte.model.Passenger;
import com.deloitte.model.User;
import com.deloitte.service.BookingService;
import com.deloitte.service.FlightService;
import com.deloitte.util.AppConstants;  

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private FlightService flightService;

    @Autowired
    private BookingService bookingService;

    /**
     * Show booking form for a specific flight
     * GET /booking/form
     */
    @GetMapping("/form")
    public String showBookingForm(
            @RequestParam("flightId") Long flightId,
            @RequestParam(value = "travelDate", required = false) String travelDate,  
            Model model,
            HttpSession session) {
        
        try {
            // Fetch fresh flight data from database
            Flight flight = flightService.getFlightById(flightId);
            
            if (flight == null) {
                model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_FLIGHT_NOT_FOUND);  
                return AppConstants.REDIRECT_FLIGHT_HOME;  
            }
            
            // Check if flight is still available
            if (flight.getAvailable_seats() <= 0) {
                model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_FLIGHT_FULLY_BOOKED);
                return AppConstants.REDIRECT_FLIGHT_HOME;  
            }
            
            // ✅ If travelDate is empty/null, use flight's departure date
            LocalDate journeyDate;
            if (travelDate == null || travelDate.trim().isEmpty()) {
                journeyDate = flight.getDeparture_time().toLocalDate();
                travelDate = journeyDate.toString();  // Update for display
            } else {
                journeyDate = LocalDate.parse(travelDate);
            }
            
            // Create BookingFormDTO with travel date
            BookingFormDTO bookingFormDTO = new BookingFormDTO();
            bookingFormDTO.setFlightId(flightId);
            bookingFormDTO.setJourneyDate(journeyDate);  
            bookingFormDTO.setPassengerCount(1); // Default
            
            // Add to model
            model.addAttribute(AppConstants.ATTR_BOOKING_FORM_DTO, bookingFormDTO); 
            model.addAttribute(AppConstants.ATTR_FLIGHT, flight);  
            model.addAttribute(AppConstants.ATTR_TRAVEL_DATE, travelDate);  
            
            // Store in session for later use
            session.setAttribute(AppConstants.SESSION_SELECTED_FLIGHT, flight); 
            session.setAttribute(AppConstants.SESSION_TRAVEL_DATE, travelDate);  
            
        } catch (Exception e) {
            model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_LOADING_FLIGHT + e.getMessage());  // ✅ CHANGED
            return AppConstants.REDIRECT_FLIGHT_HOME;  
        }
        
        return AppConstants.VIEW_BOOKING_FORM;  
    }

    /**
     * Process passenger count using BookingFormDTO
     * POST /booking/passengers
     */
    @PostMapping("/passengers")
    public String processPassengerCount(
            @Valid @ModelAttribute(AppConstants.ATTR_BOOKING_FORM_DTO) BookingFormDTO bookingFormDTO,  
            BindingResult bindingResult,
            Model model,
            HttpSession session) {
        
        try {
            Flight sessionFlight = (Flight) session.getAttribute(AppConstants.SESSION_SELECTED_FLIGHT);  
            
            if (sessionFlight == null) {
                model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_SESSION_EXPIRED);  
                return AppConstants.REDIRECT_FLIGHT_HOME; 
            }
            
            // Fetch fresh flight data
            Flight flight = flightService.getFlightById(sessionFlight.getId());
            
            if (flight == null) {
                model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_FLIGHT_NOT_FOUND);  
                return AppConstants.REDIRECT_FLIGHT_HOME;  
            }
            
            // Check for validation errors
            if (bindingResult.hasErrors()) {
                model.addAttribute(AppConstants.ATTR_FLIGHT, flight);  
                model.addAttribute(AppConstants.ATTR_TRAVEL_DATE, bookingFormDTO.getJourneyDate().toString());  
                return AppConstants.VIEW_BOOKING_FORM;  
            }
            
            // Check if enough seats available
            if (bookingFormDTO.getPassengerCount() > flight.getAvailable_seats()) {
                model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE,  
                    String.format(AppConstants.ERR_ONLY_SEATS_AVAILABLE, flight.getAvailable_seats()));  
                model.addAttribute(AppConstants.ATTR_FLIGHT, flight);  
                model.addAttribute(AppConstants.ATTR_TRAVEL_DATE, bookingFormDTO.getJourneyDate().toString());  
                return AppConstants.VIEW_BOOKING_FORM;  
            }
            
            // Update session with fresh data
            session.setAttribute(AppConstants.SESSION_SELECTED_FLIGHT, flight);  
            session.setAttribute(AppConstants.SESSION_PASSENGER_COUNT, bookingFormDTO.getPassengerCount());  
            session.setAttribute(AppConstants.SESSION_JOURNEY_DATE, bookingFormDTO.getJourneyDate());  
            
            // Create empty passenger DTOs for form
            List<PassengerDTO> passengers = new ArrayList<>();
            for (int i = 0; i < bookingFormDTO.getPassengerCount(); i++) {
                passengers.add(new PassengerDTO());
            }
            
            model.addAttribute(AppConstants.ATTR_PASSENGERS, passengers);  
            model.addAttribute(AppConstants.ATTR_FLIGHT, flight);  
            model.addAttribute(AppConstants.ATTR_TRAVEL_DATE, bookingFormDTO.getJourneyDate().toString());  
            model.addAttribute(AppConstants.ATTR_PASSENGER_COUNT, bookingFormDTO.getPassengerCount()); 
            
        } catch (Exception e) {
            model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_PROCESSING_REQUEST + e.getMessage()); 
            return AppConstants.REDIRECT_FLIGHT_HOME;  
        }
        
        return AppConstants.VIEW_PASSENGER_DETAILS;  
    }

    /**
     * Process passenger details using PassengerDTO list
     * POST /booking/confirm
     */
    @PostMapping("/confirm")
    public String confirmBooking(
            @RequestParam("passengerNames[]") String[] passengerNames,
            @RequestParam("passengerAges[]") int[] passengerAges,
            @RequestParam("passengerGenders[]") String[] passengerGenders,
            Model model,
            HttpSession session) {
        
        System.out.println("=== SESSION DEBUG ===");
        System.out.println("Session ID: " + session.getId());
        System.out.println("loggedInUser: " + session.getAttribute(AppConstants.SESSION_LOGGED_IN_USER));  
        System.out.println("selectedFlight: " + session.getAttribute(AppConstants.SESSION_SELECTED_FLIGHT));  
        System.out.println("journeyDate: " + session.getAttribute(AppConstants.SESSION_JOURNEY_DATE));  
        System.out.println("passengerCount: " + session.getAttribute(AppConstants.SESSION_PASSENGER_COUNT));  
        System.out.println("==================");
        
        try {
            // Get data from session
            User user = (User) session.getAttribute(AppConstants.SESSION_LOGGED_IN_USER); 
            Flight flight = (Flight) session.getAttribute(AppConstants.SESSION_SELECTED_FLIGHT);  
            LocalDate journeyDate = (LocalDate) session.getAttribute(AppConstants.SESSION_JOURNEY_DATE);  
            Integer passengerCount = (Integer) session.getAttribute(AppConstants.SESSION_PASSENGER_COUNT);  
            
            if (user == null) {
                return AppConstants.REDIRECT_LOGIN; 
            }
            
            if (flight == null || passengerCount == null) {
                model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_SESSION_EXPIRED);
                return AppConstants.REDIRECT_FLIGHT_HOME; 
            }
            
            // Create passengers list from arrays
            List<Passenger> passengers = new ArrayList<>();
            for (int i = 0; i < passengerCount; i++) {
                Passenger passenger = new Passenger();
                passenger.setName(passengerNames[i]);
                passenger.setAge(passengerAges[i]);
                passenger.setGender(passengerGenders[i]);
                passengers.add(passenger);
            }
            
            // Create booking
            Booking booking = new Booking();
            booking.setUser(user);
            booking.setFlight(flight);
            booking.setBookingDate(LocalDate.now());
            booking.setJourneyDate(journeyDate);
            booking.setNumberOfPassengers(passengerCount);
            booking.setTotalAmount(flight.getPrice_per_seat() * passengerCount);
            booking.setStatus(AppConstants.STATUS_CONFIRMED);
            
            // Save booking with passengers
            bookingService.createBooking(booking, passengers);
            
            // Clear session data
            session.removeAttribute(AppConstants.SESSION_SELECTED_FLIGHT);  
            session.removeAttribute(AppConstants.SESSION_JOURNEY_DATE);  
            session.removeAttribute(AppConstants.SESSION_PASSENGER_COUNT);
            
            model.addAttribute(AppConstants.ATTR_SUCCESS_MESSAGE,  
                AppConstants.MSG_BOOKING_CONFIRMED + booking.getBookingId());  
            model.addAttribute(AppConstants.ATTR_BOOKING, booking);  
            model.addAttribute(AppConstants.ATTR_PASSENGERS, passengers);  
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
            String formattedDate = booking.getJourneyDate().format(formatter);
            model.addAttribute(AppConstants.ATTR_FORMATTED_JOURNEY_DATE, formattedDate);  
            
            return AppConstants.VIEW_BOOKING_CONFIRMATION;  
            
        } catch (Exception e) {
            model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_CREATING_BOOKING + e.getMessage());  // ✅ CHANGED
            e.printStackTrace();
            return AppConstants.REDIRECT_FLIGHT_HOME;  
        }
    }

    /**
     * Cancel booking
     * POST /booking/cancel
     */
    @PostMapping("/cancel")
    public String cancelBooking(
            @RequestParam("bookingId") Long bookingId,
            Model model,
            HttpSession session) {
        
        try {
            User user = (User) session.getAttribute(AppConstants.SESSION_LOGGED_IN_USER);  
            
            if (user == null) {
                return AppConstants.REDIRECT_LOGIN;  
            }
            
            bookingService.cancelBooking(bookingId);
            model.addAttribute(AppConstants.ATTR_SUCCESS_MESSAGE, AppConstants.MSG_BOOKING_CANCELLED);  
            
        } catch (Exception e) {
            model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE, AppConstants.ERR_CANCELLING_BOOKING + e.getMessage()); 
        }
        
        return AppConstants.REDIRECT_USER_BOOKINGS;  
    }
}
