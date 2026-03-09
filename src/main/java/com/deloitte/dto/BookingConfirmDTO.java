package com.deloitte.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class BookingConfirmDTO {

    @NotEmpty(message = "At least one passenger is required")
    @Valid
    private List<PassengerDTO> passengers;

    // Constructors
    public BookingConfirmDTO() {}

    public BookingConfirmDTO(List<PassengerDTO> passengers) {
        this.passengers = passengers;
    }

    // Getters and Setters
    public List<PassengerDTO> getPassengers() {
        return passengers;
    }

    public void setPassengers(List<PassengerDTO> passengers) {
        this.passengers = passengers;
    }

    @Override
    public String toString() {
        return "BookingConfirmDTO{passengers=" + passengers + '}';
    }
}
