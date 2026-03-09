package com.deloitte.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Booking implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long bookingId;
    private LocalDate bookingDate;
    private LocalDate journeyDate;
    private String status; // "CONFIRMED", "CANCELLED"
    private Long flightId;
    private Long userId;
    private int numberOfPassengers;
    private double totalAmount;

    // Transient fields for display purposes (not stored in DB)
    private Flight flight;
    private User user;

    public Booking() {
    }

    public Booking(Long bookingId, LocalDate bookingDate, LocalDate journeyDate, 
                   Integer seats, Double totalPrice, String status, 
                   Long flightId, Long userId, int numberOfPassengers, double totalAmount) {
        this.bookingId = bookingId;
        this.bookingDate = bookingDate;
        this.journeyDate = journeyDate;
        this.status = status;
        this.flightId = flightId;
        this.userId = userId;
        this.numberOfPassengers=numberOfPassengers;
        this.totalAmount=totalAmount;
    }

    // Getters and Setters
    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    public void setJourneyDate(LocalDate journeyDate) {
        this.journeyDate = journeyDate;
    }

    

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    

    // Helper methods
    public boolean isConfirmed() {
        return "CONFIRMED".equalsIgnoreCase(this.status);
    }

    public boolean isCancelled() {
        return "CANCELLED".equalsIgnoreCase(this.status);
    }

	@Override
	public String toString() {
		return "Booking [bookingId=" + bookingId + ", bookingDate=" + bookingDate + ", journeyDate=" + journeyDate
				+ ", status=" + status + ", flightId=" + flightId + ", userId=" + userId + ", numberOfPassengers="
				+ numberOfPassengers + ", totalAmount=" + totalAmount + ", flight=" + flight + ", user=" + user + "]";
	}

    
}
