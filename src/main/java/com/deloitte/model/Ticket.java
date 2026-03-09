package com.deloitte.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Ticket implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long pnrNo;
    private String passengerName;
    private String gender; // "Male", "Female", "Other"
    private Integer age;
    private LocalDate journeyDate;
    private String seatNo;
    private String status; // "CONFIRMED", "CANCELLED"
    private Long bookingId;

    // Transient field for display purposes
    private Booking booking;

    public Ticket() {
    }

    public Ticket(Long pnrNo, String passengerName, String gender, Integer age,
                  LocalDate journeyDate, String seatNo, String status, Long bookingId) {
        this.pnrNo = pnrNo;
        this.passengerName = passengerName;
        this.gender = gender;
        this.age = age;
        this.journeyDate = journeyDate;
        this.seatNo = seatNo;
        this.status = status;
        this.bookingId = bookingId;
    }

    // Getters and Setters
    public Long getPnrNo() {
        return pnrNo;
    }

    public void setPnrNo(Long pnrNo) {
        this.pnrNo = pnrNo;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public LocalDate getJourneyDate() {
        return journeyDate;
    }

    public void setJourneyDate(LocalDate journeyDate) {
        this.journeyDate = journeyDate;
    }

    public String getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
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
        return "Ticket{" +
                "pnrNo=" + pnrNo +
                ", passengerName='" + passengerName + '\'' +
                ", gender='" + gender + '\'' +
                ", age=" + age +
                ", journeyDate=" + journeyDate +
                ", seatNo='" + seatNo + '\'' +
                ", status='" + status + '\'' +
                ", bookingId=" + bookingId +
                '}';
    }
}
