package com.deloitte.dao.impl;

import com.deloitte.dao.FlightDAO;
import com.deloitte.dto.FlightSearchDTO;
import com.deloitte.model.Flight;
import com.deloitte.util.DBQueries;  
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class FlightDAOImpl implements FlightDAO {

    @Autowired
    private DataSource dataSource;

    @Override
    public void updateAvailableSeats(Long flightId, int availableSeats) {
        // ✅ USE DBQueries constant
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DBQueries.FLIGHT_UPDATE_AVAILABLE_SEATS)) {
            
            pstmt.setInt(1, availableSeats);
            pstmt.setLong(2, flightId);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Error updating available seats: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Flight> searchFlights(FlightSearchDTO searchDTO) {
        List<Flight> flights = new ArrayList<>();
        
        // ⚠️ NOTE: DBQueries.FLIGHT_SEARCH requires a date parameter
        // If you need optional date filtering, add a new constant to DBQueries
        // For now, using the standard search query which requires all parameters
        
        // Build SQL dynamically based on whether date is provided
        StringBuilder sql = new StringBuilder(
            "SELECT * FROM flight WHERE source = ? AND destination = ?"
        );
        
        boolean hasDate = searchDTO.getTravelDate() != null;
        if (hasDate) {
            sql.append(" AND DATE(departure_time) = ?");
        }
        
        sql.append(" AND available_seats > 0");
        
        System.out.println("DAO SQL: " + sql.toString());
        System.out.println("DAO Parameters - Source: " + searchDTO.getSource() + 
                         ", Destination: " + searchDTO.getDestination() + 
                         ", Date: " + searchDTO.getTravelDate());
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            
            pstmt.setString(1, searchDTO.getSource());
            pstmt.setString(2, searchDTO.getDestination());
            
            if (hasDate) {
                pstmt.setDate(3, Date.valueOf(searchDTO.getTravelDate()));
            }
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                flights.add(mapResultSetToFlight(rs));
            }
            
            System.out.println("DAO found " + flights.size() + " flights");
            
        } catch (SQLException e) {
            throw new RuntimeException("Error searching flights: " + e.getMessage(), e);
        }
        
        return flights;
    }

    @Override
    public List<Flight> getAllFlights() {
        List<Flight> flights = new ArrayList<>();
        
        // ✅ USE DBQueries constant
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DBQueries.FLIGHT_FIND_ALL);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                flights.add(mapResultSetToFlight(rs));
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Error getting all flights: " + e.getMessage(), e);
        }
        
        return flights;
    }

    @Override
    public Flight getFlightById(Long flightId) {
        // ✅ USE DBQueries constant
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DBQueries.FLIGHT_FIND_BY_ID)) {
            
            pstmt.setLong(1, flightId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToFlight(rs);
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Error getting flight by ID: " + e.getMessage(), e);
        }
        
        return null;
    }

    @Override
    public void addFlight(Flight flight) {
        // ✅ USE DBQueries constant
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DBQueries.FLIGHT_INSERT)) {
            
            pstmt.setString(1, flight.getFlightNumber());
            pstmt.setString(2, flight.getSource());
            pstmt.setString(3, flight.getDestination());
            pstmt.setTimestamp(4, Timestamp.valueOf(flight.getDeparture_time()));
            pstmt.setTimestamp(5, Timestamp.valueOf(flight.getArrival_time()));
            pstmt.setInt(6, flight.getCapacity());
            pstmt.setInt(7, flight.getAvailable_seats());
            pstmt.setDouble(8, flight.getPrice_per_seat());
            
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Error adding flight: " + e.getMessage(), e);
        }
    }

    @Override
    public void updateFlight(Flight flight) {
        // ✅ USE DBQueries constant
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DBQueries.FLIGHT_UPDATE)) {
            
            pstmt.setString(1, flight.getFlightNumber());
            pstmt.setString(2, flight.getSource());
            pstmt.setString(3, flight.getDestination());
            pstmt.setTimestamp(4, Timestamp.valueOf(flight.getDeparture_time()));
            pstmt.setTimestamp(5, Timestamp.valueOf(flight.getArrival_time()));
            pstmt.setInt(6, flight.getCapacity());
            pstmt.setInt(7, flight.getAvailable_seats());
            pstmt.setDouble(8, flight.getPrice_per_seat());
            pstmt.setLong(9, flight.getId());
            
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Error updating flight: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteFlight(Long flightId) {
        // ✅ USE DBQueries constant
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DBQueries.FLIGHT_DELETE_BY_ID)) {
            
            pstmt.setLong(1, flightId);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting flight: " + e.getMessage(), e);
        }
    }

    /**
     * Helper method to map ResultSet to Flight object
     */
    private Flight mapResultSetToFlight(ResultSet rs) throws SQLException {
        Flight flight = new Flight();
        flight.setId(rs.getLong("flight_id"));
        flight.setFlightNumber(rs.getString("flight_number"));
        flight.setSource(rs.getString("source"));
        flight.setDestination(rs.getString("destination"));
        flight.setDeparture_time(rs.getTimestamp("departure_time").toLocalDateTime());
        flight.setArrival_time(rs.getTimestamp("arrival_time").toLocalDateTime());
        flight.setCapacity(rs.getInt("capacity"));
        flight.setAvailable_seats(rs.getInt("available_seats"));
        flight.setPrice_per_seat(rs.getDouble("price_per_seat"));
        return flight;
    }
}
