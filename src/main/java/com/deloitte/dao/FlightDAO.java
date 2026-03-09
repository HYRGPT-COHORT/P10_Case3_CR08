package com.deloitte.dao;

import com.deloitte.dto.FlightSearchDTO;
import com.deloitte.model.Flight;
import java.util.List;

public interface FlightDAO {
    
    /**
     * Search flights based on search criteria
     */
    List<Flight> searchFlights(FlightSearchDTO searchDTO);
    
    /**
     * Get all flights
     */
    List<Flight> getAllFlights();
    
    /**
     * Get flight by ID
     */
    Flight getFlightById(Long flightId);
    
    /**
     * Add a new flight
     */
    void addFlight(Flight flight);
    
    /**
     * Update existing flight
     */
    void updateFlight(Flight flight);
    
    /**
     * Delete flight by ID
     */
    void deleteFlight(Long flightId);
    void updateAvailableSeats(Long flightId, int availableSeats);

}
