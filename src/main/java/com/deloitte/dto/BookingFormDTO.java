package com.deloitte.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class BookingFormDTO {

    @NotNull(message = "Flight ID is required")
    private Long flightId;

    @NotNull(message = "Journey date is required")
    private LocalDate journeyDate;

    @NotNull(message = "Number of passengers is required")
    @Min(value = 1, message = "At least 1 passenger is required")
    @Max(value = 10, message = "Maximum 10 passengers allowed")
    private Integer passengerCount;

    // Constructors
    public BookingFormDTO() {}

    public BookingFormDTO(Long flightId, LocalDate journeyDate, Integer passengerCount) {
        this.flightId = flightId;
        this.journeyDate = journeyDate;
        this.passengerCount = passengerCount;
    }

    // Getters and Setters
    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    public void setJourneyDate(LocalDate journeyDate) {
        this.journeyDate = journeyDate;
    }

    public Integer getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(Integer passengerCount) {
        this.passengerCount = passengerCount;
    }

    @Override
    public String toString() {
        return "BookingFormDTO{" +
                "flightId=" + flightId +
                ", journeyDate=" + journeyDate +
                ", passengerCount=" + passengerCount +
                '}';
    }
}
