package com.deloitte.service.impl;

import com.deloitte.dao.FlightDAO;
import com.deloitte.dto.FlightSearchDTO;
import com.deloitte.model.Flight;
import com.deloitte.service.FlightService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightDAO flightDAO;

    @Override
    public List<Flight> searchFlights(FlightSearchDTO searchDTO) {
        return flightDAO.searchFlights(searchDTO);
    }

    @Override
    public List<Flight> getAllFlights() {
        return flightDAO.getAllFlights();
    }

    @Override
    public Flight getFlightById(Long flightId) {
        return flightDAO.getFlightById(flightId);
    }

    @Override
    public void addFlight(Flight flight) {
        flightDAO.addFlight(flight);
    }

    @Override
    public void updateFlight(Flight flight) {
        flightDAO.updateFlight(flight);
    }

    @Override
    public void deleteFlight(Long flightId) {
        flightDAO.deleteFlight(flightId);
    }
}
