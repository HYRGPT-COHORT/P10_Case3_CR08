package com.deloitte.controller;

import com.deloitte.model.Booking;
import com.deloitte.model.Flight;
import com.deloitte.model.User;
import com.deloitte.service.BookingService;
import com.deloitte.service.FlightService;
import com.deloitte.service.UserService;
import com.deloitte.util.AppConstants;  

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private FlightService flightService;
    
    @Autowired
    private BookingService bookingService;

    @Autowired
    private UserService userService;

    /**
     * Show admin dashboard with stats and recent bookings
     * GET /admin/dashboard
     */
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        // Get all data
        List<Flight> allFlights = flightService.getAllFlights();
        List<Booking> allBookings = bookingService.getAllBookings();
        
        // Calculate stats
        int totalFlights = allFlights.size();
        int totalBookings = allBookings.size();
        int totalUsers = userService.findAll().size();
        
        // Calculate total revenue
        double totalRevenue = allBookings.stream()
            .mapToDouble(booking -> booking != null ? booking.getTotalAmount() : 0.0)
            .sum();
        
        // Get recent bookings (last 5)
        List<Booking> recentBookings = allBookings.stream()
            .sorted((b1, b2) -> {
                if (b1.getBookingDate() == null) return 1;
                if (b2.getBookingDate() == null) return -1;
                return b2.getBookingDate().compareTo(b1.getBookingDate());
            })
            .limit(5)
            .collect(Collectors.toList());
        
        // Create maps for enriched data
        Map<Long, String> userEmails = new HashMap<>();
        Map<Long, String> flightNumbers = new HashMap<>();
        
        for (Booking booking : recentBookings) {
            if (booking.getBookingId() == null) continue;
            
            // Get user email (with null check)
            if (booking.getUserId() != null) {
                Optional<User> user = userService.findById(booking.getUserId());
                userEmails.put(booking.getBookingId(), user.map(User::getEmail).orElse("Unknown User"));
            } else {
                userEmails.put(booking.getBookingId(), "No User");
            }
            
            // Get flight number (with null check)
            if (booking.getFlightId() != null) {
                Flight flight = flightService.getFlightById(booking.getFlightId());
                flightNumbers.put(booking.getBookingId(), flight != null ? flight.getFlightNumber() : "Flight Deleted");
            } else {
                flightNumbers.put(booking.getBookingId(), "No Flight");
            }
        }
        
        // ✅ USE AppConstants for attribute keys where available
        model.addAttribute("totalFlights", totalFlights);
        model.addAttribute("totalBookings", totalBookings);
        model.addAttribute("totalRevenue", totalRevenue);
        model.addAttribute("recentBookings", recentBookings);
        model.addAttribute("userEmails", userEmails);
        model.addAttribute("flightNumbers", flightNumbers);
        model.addAttribute(AppConstants.ATTR_FLIGHTS, allFlights);   
        model.addAttribute("totalUsers", totalUsers);
        
        return AppConstants.VIEW_ADMIN_DASHBOARD;   
    }

    /**
     * Show add flight form
     * GET /admin/flights/add
     */
    @GetMapping("/flights/add")
    public String showAddFlightForm() {
        return "add-flight";  // No constant defined in AppConstants
    }

    /**
     * Handle add flight form submission
     * POST /admin/flights/add
     */
    @PostMapping("/flights/add")
    public String addFlight(
            @RequestParam("flightNumber") String flightNumber,
            @RequestParam("source") String source,
            @RequestParam("destination") String destination,
            @RequestParam("departureTime") String departureTime,
            @RequestParam("arrivalTime") String arrivalTime,
            @RequestParam("capacity") int capacity,
            @RequestParam("pricePerSeat") double pricePerSeat,
            RedirectAttributes redirectAttributes) {

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
            LocalDateTime departure = LocalDateTime.parse(departureTime, formatter);
            LocalDateTime arrival = LocalDateTime.parse(arrivalTime, formatter);

            if (!departure.isBefore(arrival)) {
                // ✅ USE AppConstants for flash attribute key
                redirectAttributes.addFlashAttribute(
                    AppConstants.ATTR_ERROR_MESSAGE,
                    "Arrival time must be after departure time."
                );
                return "redirect:/admin/flights/add";
            }

            Flight flight = new Flight();
            flight.setFlightNumber(flightNumber);
            flight.setSource(source);
            flight.setDestination(destination);
            flight.setDeparture_time(departure);
            flight.setArrival_time(arrival);
            flight.setCapacity(capacity);
            flight.setAvailable_seats(capacity);
            flight.setPrice_per_seat(pricePerSeat);

            flightService.addFlight(flight);

            // ✅ USE AppConstants for flash attribute key and message
            redirectAttributes.addFlashAttribute(
                AppConstants.ATTR_SUCCESS_MESSAGE,
                AppConstants.MSG_FLIGHT_ADDED
            );
            
            return AppConstants.REDIRECT_ADMIN_DASHBOARD;   

        } catch (Exception e) {
            // ✅ USE AppConstants for flash attribute key
            redirectAttributes.addFlashAttribute(
                AppConstants.ATTR_ERROR_MESSAGE,
                "Error adding flight: " + e.getMessage()
            );
            return "redirect:/admin/flights/add";
        }
    }

    /**
     * Show all flights (view flights page)
     * GET /admin/flights/view
     */
    @GetMapping("/flights/view")
    public String viewFlights(Model model) {
        List<Flight> allFlights = flightService.getAllFlights();
        LocalDateTime now = LocalDateTime.now();
        
        // Split into upcoming and completed
        List<Flight> upcomingFlights = allFlights.stream()
            .filter(f -> f.getDeparture_time().isAfter(now))
            .sorted((f1, f2) -> f1.getDeparture_time().compareTo(f2.getDeparture_time()))
            .collect(Collectors.toList());
            
        List<Flight> completedFlights = allFlights.stream()
            .filter(f -> f.getDeparture_time().isBefore(now))
            .sorted((f1, f2) -> f2.getDeparture_time().compareTo(f1.getDeparture_time()))
            .collect(Collectors.toList());
        
        model.addAttribute("upcomingFlights", upcomingFlights);
        model.addAttribute("completedFlights", completedFlights);
        
        return "view-flights";  // No constant defined in AppConstants
    }

    /**
     * Show edit flight form
     * GET /admin/flights/edit/{id}
     */
    @GetMapping("/flights/edit/{id}")
    public String showEditFlightForm(@PathVariable("id") Long flightId, Model model, RedirectAttributes redirectAttributes) {
        Flight flight = flightService.getFlightById(flightId);
        if (flight == null) {
            // ✅ USE AppConstants for flash attribute key and error message
            redirectAttributes.addFlashAttribute(
                AppConstants.ATTR_ERROR_MESSAGE,
                AppConstants.ERR_FLIGHT_NOT_FOUND
            );
            return "redirect:/admin/flights/view";
        }
        model.addAttribute(AppConstants.ATTR_FLIGHT, flight);   
        return "edit-flight";  // No constant defined in AppConstants
    }

    /**
     * Handle edit flight form submission
     * POST /admin/flights/edit/{id}
     */
    @PostMapping("/flights/edit/{id}")
    public String updateFlight(
            @PathVariable("id") Long flightId,
            @RequestParam("flightNumber") String flightNumber,
            @RequestParam("source") String source,
            @RequestParam("destination") String destination,
            @RequestParam("departureTime") String departureTime,
            @RequestParam("arrivalTime") String arrivalTime,
            @RequestParam("capacity") int capacity,
            @RequestParam("availableSeats") int availableSeats,
            @RequestParam("pricePerSeat") double pricePerSeat,
            RedirectAttributes redirectAttributes) {

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
            LocalDateTime departure = LocalDateTime.parse(departureTime, formatter);
            LocalDateTime arrival = LocalDateTime.parse(arrivalTime, formatter);

            if (!departure.isBefore(arrival)) {
                // ✅ USE AppConstants for flash attribute key
                redirectAttributes.addFlashAttribute(
                    AppConstants.ATTR_ERROR_MESSAGE,
                    "Arrival time must be after departure time."
                );
                return "redirect:/admin/flights/edit/" + flightId;
            }

            Flight flight = new Flight();
            flight.setId(flightId);
            flight.setFlightNumber(flightNumber);
            flight.setSource(source);
            flight.setDestination(destination);
            flight.setDeparture_time(departure);
            flight.setArrival_time(arrival);
            flight.setCapacity(capacity);
            flight.setAvailable_seats(availableSeats);
            flight.setPrice_per_seat(pricePerSeat);

            flightService.updateFlight(flight);

            // ✅ USE AppConstants for flash attribute key
            redirectAttributes.addFlashAttribute(
                AppConstants.ATTR_SUCCESS_MESSAGE,
                "Flight updated successfully!"
            );
            return "redirect:/admin/flights/view";

        } catch (Exception e) {
            // ✅ USE AppConstants for flash attribute key
            redirectAttributes.addFlashAttribute(
                AppConstants.ATTR_ERROR_MESSAGE,
                "Error updating flight: " + e.getMessage()
            );
            return "redirect:/admin/flights/edit/" + flightId;
        }
    }

    /**
     * Handle delete flight
     * POST /admin/flights/delete/{id}
     */
    @PostMapping("/flights/delete/{id}")
    public String deleteFlight(@PathVariable("id") Long flightId, RedirectAttributes redirectAttributes) {
        try {
            flightService.deleteFlight(flightId);
            // ✅ USE AppConstants for flash attribute key
            redirectAttributes.addFlashAttribute(
                AppConstants.ATTR_SUCCESS_MESSAGE,
                "Flight deleted successfully!"
            );
        } catch (Exception e) {
            // ✅ USE AppConstants for flash attribute key
            redirectAttributes.addFlashAttribute(
                AppConstants.ATTR_ERROR_MESSAGE,
                "Error deleting flight: " + e.getMessage()
            );
        }
        return "redirect:/admin/flights/view";
    }

    @GetMapping("/bookings")
    public String viewAllBookings(Model model) {
        List<Booking> allBookings = bookingService.getAllBookings();
        
        // Sort by most recent first
        allBookings.sort((b1, b2) -> b2.getBookingDate().compareTo(b1.getBookingDate()));
        
        model.addAttribute(AppConstants.ATTR_BOOKINGS, allBookings);   
        return "admin-bookings";  // No constant defined in AppConstants
    }
}
