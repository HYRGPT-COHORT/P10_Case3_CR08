package com.deloitte.model;

public class Passenger {
    
    private Long id;
    private Booking booking;
    private String name;
    private int age;
    private String gender;
    private String status;
    
    // Constructors
    public Passenger() {
    }
    
    public Passenger(String name, int age, String gender, String status) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.status=status;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Booking getBooking() {
        return booking;
    }
    
    public void setBooking(Booking booking) {
        this.booking = booking;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getStatus() {
    	return status;
    }
    public void setStatus(String status) {
    	this.status=status;
    }

	@Override
	public String toString() {
		return "Passenger [id=" + id + ", booking=" + booking + ", name=" + name + ", age=" + age + ", gender=" + gender
				+ ", status=" + status + "]";
	}
    
    
}
