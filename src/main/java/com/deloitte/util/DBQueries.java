package com.deloitte.util;

/**
 * DBQueries - Single source of truth for all SQL queries in the application.
 * 
 * Organised by domain: User, Flight, Booking, Passenger (Ticket).
 * All DAO implementations must reference constants from this class
 * instead of defining inline SQL strings.
 * 
 * This promotes maintainability — schema changes only need to be
 * updated in one place.
 */
public final class DBQueries {

    // ============================================================
    // Private constructor - prevents instantiation of utility class
    // ============================================================
    private DBQueries() {
        throw new UnsupportedOperationException("DBQueries is a utility class");
    }

    // ============================================================
    // USER QUERIES
    // ============================================================

    /** Retrieve a single user by their email address */
    public static final String USER_FIND_BY_EMAIL =
        "SELECT * FROM users WHERE email = ?";

    /** Retrieve a single user by their primary key */
    public static final String USER_FIND_BY_ID =
        "SELECT * FROM users WHERE user_id = ?";

    /** Retrieve all users ordered alphabetically by email */
    public static final String USER_FIND_ALL =
        "SELECT * FROM users ORDER BY email";

    /** Insert a new user record; returns generated user_id */
    public static final String USER_INSERT =
        "INSERT INTO users (email, password, role) VALUES (?, ?, ?)";

    /** Update an existing user's email, password, and role */
    public static final String USER_UPDATE =
        "UPDATE users SET email = ?, password = ?, role = ? WHERE user_id = ?";

    /** Delete a user by primary key */
    public static final String USER_DELETE_BY_ID =
        "DELETE FROM users WHERE user_id = ?";

    /** Check whether a user with the given email already exists */
    public static final String USER_EXISTS_BY_EMAIL =
        "SELECT COUNT(*) FROM users WHERE email = ?";

    // ============================================================
    // FLIGHT QUERIES
    // ============================================================

    /** Retrieve all flights ordered by most recent departure */
    public static final String FLIGHT_FIND_ALL =
        "SELECT * FROM flight ORDER BY departure_time DESC";

    /** Retrieve a single flight by its primary key */
    public static final String FLIGHT_FIND_BY_ID =
        "SELECT * FROM flight WHERE flight_id = ?";

    /**
     * Search available flights by source, destination, and travel date.
     * Only returns flights with at least one available seat.
     */
    public static final String FLIGHT_SEARCH =
        "SELECT * FROM flight " +
        "WHERE source = ? AND destination = ? " +
        "AND DATE(departure_time) = ? " +
        "AND available_seats > 0";

    /** Insert a new flight record */
    public static final String FLIGHT_INSERT =
        "INSERT INTO flight (flight_number, source, destination, " +
        "departure_time, arrival_time, capacity, available_seats, price_per_seat) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    /** Update all mutable fields of an existing flight */
    public static final String FLIGHT_UPDATE =
        "UPDATE flight SET flight_number = ?, source = ?, destination = ?, " +
        "departure_time = ?, arrival_time = ?, capacity = ?, " +
        "available_seats = ?, price_per_seat = ? " +
        "WHERE flight_id = ?";

    /** Update only the available_seats count for a flight (used after booking/cancel) */
    public static final String FLIGHT_UPDATE_AVAILABLE_SEATS =
        "UPDATE flight SET available_seats = ? WHERE flight_id = ?";

    /** Delete a flight by primary key */
    public static final String FLIGHT_DELETE_BY_ID =
        "DELETE FROM flight WHERE flight_id = ?";

    // ============================================================
    // BOOKING QUERIES
    // ============================================================

    /**
     * Insert a new booking record.
     * Column mapping: seats = numberOfPassengers, total_price = totalAmount
     */
    public static final String BOOKING_INSERT =
        "INSERT INTO booking (user_id, flight_id, booking_date, journey_date, " +
        "seats, total_price, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

    /** Retrieve a single booking with joined user and flight details */
    public static final String BOOKING_FIND_BY_ID =
        "SELECT b.*, u.email, " +
        "f.flight_number, f.source, f.destination, f.departure_time, f.arrival_time, " +
        "f.capacity, f.price_per_seat " +
        "FROM booking b " +
        "JOIN users u ON b.user_id = u.user_id " +
        "JOIN flight f ON b.flight_id = f.flight_id " +
        "WHERE b.booking_id = ?";

    /** Retrieve all bookings for a specific user, newest first */
    public static final String BOOKING_FIND_BY_USER_ID =
        "SELECT b.*, u.email, " +
        "f.flight_number, f.source, f.destination, f.departure_time, f.arrival_time, " +
        "f.capacity, f.price_per_seat " +
        "FROM booking b " +
        "JOIN users u ON b.user_id = u.user_id " +
        "JOIN flight f ON b.flight_id = f.flight_id " +
        "WHERE b.user_id = ? " +
        "ORDER BY b.booking_date DESC";

    /** Retrieve all bookings across all users, newest first */
    public static final String BOOKING_FIND_ALL =
        "SELECT b.*, u.email, " +
        "f.flight_number, f.source, f.destination, f.departure_time, f.arrival_time, " +
        "f.capacity, f.price_per_seat " +
        "FROM booking b " +
        "JOIN users u ON b.user_id = u.user_id " +
        "JOIN flight f ON b.flight_id = f.flight_id " +
        "ORDER BY b.booking_date DESC";

    /** Update the status field of a booking (e.g. CONFIRMED → CANCELLED) */
    public static final String BOOKING_UPDATE_STATUS =
        "UPDATE booking SET status = ? WHERE booking_id = ?";

    /** Delete a booking by primary key */
    public static final String BOOKING_DELETE_BY_ID =
        "DELETE FROM booking WHERE booking_id = ?";

    // ============================================================
    // PASSENGER / TICKET QUERIES
    // ============================================================

    /**
     * Insert a new passenger ticket.
     * Note: passengers are stored in the 'ticket' table per DB schema.
     */
    public static final String PASSENGER_INSERT =
        "INSERT INTO ticket (booking_id, passenger_name, age, gender, " +
        "journey_date, seat_no, status) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?)";

    /** Retrieve a single passenger/ticket by PNR number (primary key) */
    public static final String PASSENGER_FIND_BY_ID =
        "SELECT * FROM ticket WHERE pnr_no = ?";

    /** Retrieve all passengers/tickets associated with a booking */
    public static final String PASSENGER_FIND_BY_BOOKING_ID =
        "SELECT * FROM ticket WHERE booking_id = ?";

    /** Delete a passenger/ticket record by PNR number */
    public static final String PASSENGER_DELETE_BY_ID =
        "DELETE FROM ticket WHERE pnr_no = ?";

    /** Update the status of a passenger/ticket (e.g. CONFIRMED → CANCELLED) */
    public static final String PASSENGER_UPDATE_STATUS =
        "UPDATE ticket SET status = ? WHERE pnr_no = ?";
}
