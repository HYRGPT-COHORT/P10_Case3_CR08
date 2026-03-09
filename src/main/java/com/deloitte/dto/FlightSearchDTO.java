package com.deloitte.dto;

import java.io.Serializable;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class FlightSearchDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "Source is required")
    @Size(max = 50, message = "Source must be <= 50 characters")
    private String source;

    @NotBlank(message = "Destination is required")
    @Size(max = 50, message = "Destination must be <= 50 characters")
    private String destination;

    @NotNull(message = "Travel date is required")
    @FutureOrPresent(message = "Travel date cannot be in the past")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) // expects yyyy-MM-dd
    private LocalDate travelDate;

    public FlightSearchDTO() { }

    public FlightSearchDTO(String source, String destination, LocalDate travelDate) {
        this.source = source;
        this.destination = destination;
        this.travelDate = travelDate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = (source == null) ? null : source.trim();
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = (destination == null) ? null : destination.trim();
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    @Override
    public String toString() {
        return "FlightSearchDTO{" +
                "source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", travelDate=" + travelDate +
                '}';
    }
}
