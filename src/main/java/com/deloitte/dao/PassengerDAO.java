package com.deloitte.dao;

import com.deloitte.model.Passenger;
import java.util.List;

public interface PassengerDAO {
    
    Passenger save(Passenger passenger);
    
    Passenger findById(Long id);
    
    List<Passenger> findByBookingId(Long bookingId);
    
    void delete(Long id);
    void updateStatus(Long passengerId, String status);
}
