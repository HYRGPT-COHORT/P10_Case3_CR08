package com.deloitte.dao.impl;

import com.deloitte.dao.BookingDAO;
import com.deloitte.model.Booking;
import com.deloitte.model.Flight;
import com.deloitte.model.User;
import com.deloitte.util.DBQueries;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

@Repository
public class BookingDAOImpl implements BookingDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ✅ REMOVED: All the private static final String constants
    // They now come from DBQueries class

    @Override
    public Booking save(Booking booking) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                DBQueries.BOOKING_INSERT,  
                Statement.RETURN_GENERATED_KEYS
            );
            ps.setLong(1, booking.getUser().getUserId());
            ps.setLong(2, booking.getFlight().getId());
            ps.setDate(3, java.sql.Date.valueOf(booking.getBookingDate()));
            ps.setDate(4, java.sql.Date.valueOf(booking.getJourneyDate()));
            ps.setInt(5, booking.getNumberOfPassengers());
            ps.setDouble(6, booking.getTotalAmount());
            ps.setString(7, booking.getStatus());
            return ps;
        }, keyHolder);
        
        booking.setBookingId(keyHolder.getKey().longValue());
        return booking;
    }

    @Override
    public Booking findById(Long id) {
        try {
            return jdbcTemplate.queryForObject(
                DBQueries.BOOKING_FIND_BY_ID,   
                new BookingRowMapper(), 
                id
            );
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<Booking> findByUserId(Long userId) {
        return jdbcTemplate.query(
            DBQueries.BOOKING_FIND_BY_USER_ID,   
            new BookingRowMapper(), 
            userId
        );
    }

    @Override
    public List<Booking> findAll() {
        return jdbcTemplate.query(
            DBQueries.BOOKING_FIND_ALL,   
            new BookingRowMapper()
        );
    }

    @Override
    public void updateStatus(Long bookingId, String status) {
        jdbcTemplate.update(
            DBQueries.BOOKING_UPDATE_STATUS,   
            status, 
            bookingId
        );
    }

    @Override
    public void delete(Long id) {
        jdbcTemplate.update(
            DBQueries.BOOKING_DELETE_BY_ID,   
            id
        );
    }

    private static class BookingRowMapper implements RowMapper<Booking> {
        @Override
        public Booking mapRow(ResultSet rs, int rowNum) throws SQLException {
            Booking booking = new Booking();
            booking.setBookingId(rs.getLong("booking_id"));
            booking.setBookingDate(rs.getDate("booking_date").toLocalDate());
            booking.setJourneyDate(rs.getDate("journey_date").toLocalDate());
            
            // Read from "seats" column (DB) → set numberOfPassengers (Java)
            booking.setNumberOfPassengers(rs.getInt("seats"));
            
            // Read from "total_price" column (DB) → set totalAmount (Java)
            booking.setTotalAmount(rs.getDouble("total_price"));
            
            booking.setStatus(rs.getString("status"));
            
            // Set the IDs
            booking.setUserId(rs.getLong("user_id"));
            booking.setFlightId(rs.getLong("flight_id"));
            
            // Set user object
            User user = new User();
            user.setUserId(rs.getLong("user_id"));
            user.setEmail(rs.getString("email"));
            booking.setUser(user);
            
            // Set flight object
            Flight flight = new Flight();
            flight.setId(rs.getLong("flight_id"));
            flight.setFlightNumber(rs.getString("flight_number"));
            flight.setSource(rs.getString("source"));
            flight.setDestination(rs.getString("destination"));
            flight.setDeparture_time(rs.getTimestamp("departure_time").toLocalDateTime());
            flight.setArrival_time(rs.getTimestamp("arrival_time").toLocalDateTime());
            flight.setCapacity(rs.getInt("capacity"));
            flight.setPrice_per_seat(rs.getDouble("price_per_seat"));
            booking.setFlight(flight);
            
            return booking;
        }
    }
}
