package com.deloitte.controller;

import com.deloitte.dto.FlightSearchDTO;
import com.deloitte.model.Flight;
import com.deloitte.service.FlightService;
import com.deloitte.util.AppConstants;  

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/flight")
public class HomeController {

    private final FlightService flightService;

    public HomeController(FlightService flightService) {
        this.flightService = flightService;
    }

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute(AppConstants.ATTR_FLIGHT_SEARCH_DTO, new FlightSearchDTO());   
        model.addAttribute(AppConstants.ATTR_FLIGHTS, flightService.getAllFlights());    
        return AppConstants.VIEW_HOME;   
    }

    @GetMapping("/search")
    public String search(@ModelAttribute(AppConstants.ATTR_FLIGHT_SEARCH_DTO) FlightSearchDTO criteria, Model model) {   
        List<Flight> flights = flightService.searchFlights(criteria);
        System.out.println("Search criteria: "+criteria.getSource()+" "+criteria.getDestination()+ " "+criteria.getTravelDate());
        System.out.println("Flights found: "+flights.size());
        model.addAttribute(AppConstants.ATTR_FLIGHTS, flights);   
        return AppConstants.VIEW_HOME;   
    }
}
