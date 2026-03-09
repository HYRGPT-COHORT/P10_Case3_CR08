package com.deloitte.controller;

import com.deloitte.dto.FlightSearchDTO;
import com.deloitte.model.Flight;
import com.deloitte.service.FlightService;
import com.deloitte.util.AppConstants;  

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    /**
     * Handle flight search from home page form - GET method
     * GET /flights/search
     */
    @GetMapping("/search")
    public String searchFlightsGet(
            @RequestParam("source") String source,
            @RequestParam("destination") String destination,
            @RequestParam(value = "travelDate", required = false) String travelDate,
            @RequestParam(value = "minPrice", required = false) Double minPrice,
            @RequestParam(value = "maxPrice", required = false) Double maxPrice,
            @RequestParam(value = "departureTimeFrom", required = false) String departureTimeFrom,
            @RequestParam(value = "departureTimeTo", required = false) String departureTimeTo,
            Model model) {

        return performSearch(source, destination, travelDate, minPrice, maxPrice, 
                           departureTimeFrom, departureTimeTo, model);
    }

    /**
     * Handle flight search from home page form - POST method
     * POST /flights/search
     */
    @PostMapping("/search")
    public String searchFlightsPost(
            @RequestParam("source") String source,
            @RequestParam("destination") String destination,
            @RequestParam(value = "travelDate", required = false) String travelDate,
            @RequestParam(value = "minPrice", required = false) Double minPrice,
            @RequestParam(value = "maxPrice", required = false) Double maxPrice,
            @RequestParam(value = "departureTimeFrom", required = false) String departureTimeFrom,
            @RequestParam(value = "departureTimeTo", required = false) String departureTimeTo,
            Model model) {

        return performSearch(source, destination, travelDate, minPrice, maxPrice, 
                           departureTimeFrom, departureTimeTo, model);
    }

    /**
     * Common search logic for both GET and POST
     */
    private String performSearch(
            String source,
            String destination,
            String travelDate,
            Double minPrice,
            Double maxPrice,
            String departureTimeFrom,
            String departureTimeTo,
            Model model) {

        try {
            // Create search criteria DTO
            FlightSearchDTO searchDTO = new FlightSearchDTO();
            searchDTO.setSource(source);
            searchDTO.setDestination(destination);
            
            // Parse travel date only if provided
            if (travelDate != null && !travelDate.trim().isEmpty()) {
                LocalDate date = LocalDate.parse(travelDate);
                searchDTO.setTravelDate(date);
                System.out.println("Searching with date: " + date);
            } else {
                System.out.println("Searching without date filter");
            }
            
            System.out.println("Searching - Source: " + source + 
                             ", Destination: " + destination);
            
            // Search flights using the service layer
            List<Flight> flights = flightService.searchFlights(searchDTO);
            System.out.println("Found flights after database search: " + flights.size());

            // Apply additional filters if provided (price range and time filters)
            if (minPrice != null || maxPrice != null || departureTimeFrom != null || departureTimeTo != null) {
                System.out.println("Applying additional filters...");
                flights = applyAdditionalFilters(flights, minPrice, maxPrice, departureTimeFrom, departureTimeTo);
            }

            // Add search parameters back to model (for display)
            model.addAttribute(AppConstants.ATTR_SOURCE, source);    
            model.addAttribute(AppConstants.ATTR_DESTINATION, destination);    
            model.addAttribute(AppConstants.ATTR_TRAVEL_DATE, travelDate);   
            model.addAttribute(AppConstants.ATTR_MIN_PRICE, minPrice);   
            model.addAttribute(AppConstants.ATTR_MAX_PRICE, maxPrice);   
            model.addAttribute(AppConstants.ATTR_DEPARTURE_TIME_FROM, departureTimeFrom);   
            model.addAttribute(AppConstants.ATTR_DEPARTURE_TIME_TO, departureTimeTo);   

            // Add flights to model
            model.addAttribute(AppConstants.ATTR_FLIGHTS, flights);   

            // Add user-friendly messages
            if (flights.isEmpty()) {
                model.addAttribute(AppConstants.ATTR_MESSAGE, AppConstants.MSG_NO_FLIGHTS_FOUND);   
            } else {
                model.addAttribute(AppConstants.ATTR_MESSAGE,   
                    String.format(AppConstants.MSG_FLIGHTS_FOUND, flights.size()));   
            }

        } catch (Exception e) {
            model.addAttribute(AppConstants.ATTR_ERROR_MESSAGE,   
                AppConstants.ERR_SEARCHING_FLIGHTS + e.getMessage());   
            e.printStackTrace();
        }

        // Return to search results page
        return AppConstants.VIEW_HOME;   
    }

    /**
     * Apply additional filters to the flight list
     * These are filters that are not handled by the database query
     */
    private List<Flight> applyAdditionalFilters(
            List<Flight> flights, 
            Double minPrice, 
            Double maxPrice,
            String departureTimeFrom, 
            String departureTimeTo) {

        System.out.println("=== APPLYING FILTERS ===");
        System.out.println("Min Price: " + minPrice);
        System.out.println("Max Price: " + maxPrice);
        System.out.println("Departure Time From: " + departureTimeFrom);
        System.out.println("Departure Time To: " + departureTimeTo);
        System.out.println("Flights before filtering: " + flights.size());

        List<Flight> filteredFlights = flights.stream()
                .filter(flight -> {
                    double flightPrice = flight.getPrice_per_seat();
                    
                    // Filter by minimum price
                    if (minPrice != null && flightPrice < minPrice) {
                        System.out.println("Filtered OUT: Flight " + flight.getId() + 
                                         " ($" + flightPrice + ") - below min price $" + minPrice);
                        return false;
                    }

                    // Filter by maximum price
                    if (maxPrice != null && flightPrice > maxPrice) {
                        System.out.println("Filtered OUT: Flight " + flight.getId() + 
                                         " ($" + flightPrice + ") - above max price $" + maxPrice);
                        return false;
                    }

                    // Filter by departure time range
                    if (departureTimeFrom != null || departureTimeTo != null) {
                        LocalTime flightDepartureTime = flight.getDeparture_time().toLocalTime();

                        // Check minimum departure time
                        if (departureTimeFrom != null && !departureTimeFrom.trim().isEmpty()) {
                            LocalTime fromTime = LocalTime.parse(departureTimeFrom);
                            if (flightDepartureTime.isBefore(fromTime)) {
                                System.out.println("Filtered OUT: Flight " + flight.getId() + 
                                                 " - departs before " + fromTime);
                                return false;
                            }
                        }

                        // Check maximum departure time
                        if (departureTimeTo != null && !departureTimeTo.trim().isEmpty()) {
                            LocalTime toTime = LocalTime.parse(departureTimeTo);
                            if (flightDepartureTime.isAfter(toTime)) {
                                System.out.println("Filtered OUT: Flight " + flight.getId() + 
                                                 " - departs after " + toTime);
                                return false;
                            }
                        }
                    }
                    
                    System.out.println("Filtered IN: Flight " + flight.getId() + 
                                     " ($" + flightPrice + ")");
                    return true;
                })
                .collect(Collectors.toList());
        
        System.out.println("Flights after filtering: " + filteredFlights.size());
        System.out.println("=== FILTERING COMPLETE ===");
        
        return filteredFlights;
    }
}
