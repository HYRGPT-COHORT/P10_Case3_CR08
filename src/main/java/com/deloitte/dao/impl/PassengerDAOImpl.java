package com.deloitte.dao.impl;

import com.deloitte.dao.PassengerDAO;
import com.deloitte.model.Passenger;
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
public class PassengerDAOImpl implements PassengerDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ✅ REMOVED: All the private static final String constants
    // They now come from DBQueries class

    @Override
    public Passenger save(Passenger passenger) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                DBQueries.PASSENGER_INSERT,   
                Statement.RETURN_GENERATED_KEYS
            );
            ps.setLong(1, passenger.getBooking().getBookingId());
            ps.setString(2, passenger.getName());
            ps.setInt(3, passenger.getAge());
            ps.setString(4, passenger.getGender());
            ps.setDate(5, java.sql.Date.valueOf(passenger.getBooking().getJourneyDate()));
            ps.setString(6, "AUTO"); // Seat assignment placeholder
            ps.setString(7, "CONFIRMED");
            return ps;
        }, keyHolder);
        
        passenger.setId(keyHolder.getKey().longValue());
        return passenger;
    }

    @Override
    public Passenger findById(Long id) {
        try {
            return jdbcTemplate.queryForObject(
                DBQueries.PASSENGER_FIND_BY_ID,   
                new PassengerRowMapper(), 
                id
            );
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<Passenger> findByBookingId(Long bookingId) {
        return jdbcTemplate.query(
            DBQueries.PASSENGER_FIND_BY_BOOKING_ID,   
            new PassengerRowMapper(), 
            bookingId
        );
    }

    @Override
    public void delete(Long id) {
        jdbcTemplate.update(
            DBQueries.PASSENGER_DELETE_BY_ID,   
            id
        );
    }

    @Override
    public void updateStatus(Long passengerId, String status) {
        // ✅ Already using DBQueries constant - cleaned up formatting
        jdbcTemplate.update(
            DBQueries.PASSENGER_UPDATE_STATUS, 
            status, 
            passengerId
        );
    }

    private static class PassengerRowMapper implements RowMapper<Passenger> {
        @Override
        public Passenger mapRow(ResultSet rs, int rowNum) throws SQLException {
            Passenger passenger = new Passenger();
            passenger.setId(rs.getLong("pnr_no"));
            passenger.setName(rs.getString("passenger_name"));
            passenger.setAge(rs.getInt("age"));
            passenger.setGender(rs.getString("gender"));
            passenger.setStatus(rs.getString("status"));
            // Optionally add seat_no if needed in Passenger model
            // passenger.setSeatNumber(rs.getString("seat_no"));
            return passenger;
        }
    }
}
