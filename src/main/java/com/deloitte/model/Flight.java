package com.deloitte.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Flight {
	
	private Long id;
	private String flightNumber;
	private String source;
	private String destination;
	private LocalDateTime departure_time;
	private LocalDateTime arrival_time;
	private int capacity;
	private int available_seats;
	private double price_per_seat;
	
	public Flight() {
		// TODO Auto-generated constructor stub
	}
	
	public Flight(Long id, String flightNumber, String source, String destination, 
			LocalDateTime departure_time, LocalDateTime arrival_time, int capacity, int available_seats, double price_per_seat) {
		super();
		this.arrival_time=arrival_time;
		this.departure_time=departure_time;
		this.destination=destination;
		this.flightNumber=flightNumber;
		this.id=id;
		this.source=source;
		this.capacity=capacity;
		this.available_seats=available_seats;
		this.price_per_seat=price_per_seat;
	}
	
	public String getDepartureTimeHHmm() {
		  return departure_time == null ? "" : departure_time.format(DateTimeFormatter.ofPattern("HH:mm"));
		}

		public String getArrivalTimeHHmm() {
		  return arrival_time == null ? "" : arrival_time.format(DateTimeFormatter.ofPattern("HH:mm"));
		}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFlightNumber() {
		return flightNumber;
	}

	public void setFlightNumber(String flightNumber) {
		this.flightNumber = flightNumber;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public LocalDateTime getDeparture_time() {
		return departure_time;
	}

	public void setDeparture_time(LocalDateTime departure_time) {
		this.departure_time = departure_time;
	}

	public LocalDateTime getArrival_time() {
		return arrival_time;
	}

	public void setArrival_time(LocalDateTime arrival_time) {
		this.arrival_time = arrival_time;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	
	public int getAvailable_seats() {
		return available_seats;
	}
	
	public void setAvailable_seats(int available_seats) {
		this.available_seats=available_seats;
	}
	

	public double getPrice_per_seat() {
		return price_per_seat;
	}

	public void setPrice_per_seat(double price_per_seat) {
		this.price_per_seat = price_per_seat;
	}

	@Override
	public String toString() {
		return "Flight [id=" + id + ", flightNumber=" + flightNumber + ", source=" + source + ", destination="
				+ destination + ", departure_time=" + departure_time + ", arrival_time=" + arrival_time + ", capacity="
				+ capacity + ", available_seats=" + available_seats + ", price_per_seat=" + price_per_seat + "]";
	}

	

	
}
