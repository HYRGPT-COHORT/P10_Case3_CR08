package com.deloitte.dao;

import com.deloitte.model.Booking;
import java.util.List;

public interface BookingDAO {
    
    Booking save(Booking booking);
    
    Booking findById(Long id);
    
    List<Booking> findByUserId(Long userId);
    
    List<Booking> findAll();
    
    void updateStatus(Long bookingId, String status);
    
    void delete(Long id);
}
