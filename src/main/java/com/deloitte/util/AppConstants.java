package com.deloitte.util;

/**
 * AppConstants - Centralized non-SQL application constants.
 * 
 * Contains role definitions, default values, session attribute keys,
 * booking/ticket statuses, and validation messages.
 * 
 * All SQL queries are maintained in DBQueries.java.
 */
public final class AppConstants {

    // ============================================================
    // Private constructor - prevents instantiation of utility class
    // ============================================================
    private AppConstants() {
        throw new UnsupportedOperationException("AppConstants is a utility class");
    }

    // ============================================================
    // USER ROLES
    // ============================================================
    public static final String ROLE_USER  = "USER";
    public static final String ROLE_ADMIN = "ADMIN";

    // ============================================================
    // SESSION ATTRIBUTE KEYS
    // ============================================================
    public static final String SESSION_LOGGED_IN_USER = "loggedInUser";
    public static final String SESSION_USER_ID        = "userId";
    public static final String SESSION_USER_ROLE      = "userRole";

    // ============================================================
    // BOOKING / TICKET STATUSES
    // ============================================================
    public static final String STATUS_CONFIRMED = "CONFIRMED";
    public static final String STATUS_CANCELLED = "CANCELLED";
    public static final String STATUS_PENDING   = "PENDING";

    // ============================================================
    // FLIGHT DEFAULTS
    // ============================================================
    /** Default seat capacity for every new flight (per project spec) */
    public static final int DEFAULT_SEAT_CAPACITY = 20;

    /** Placeholder value used for automatic seat assignment */
    public static final String SEAT_AUTO_ASSIGN = "AUTO";

    // ============================================================
    // VALIDATION CONSTRAINTS
    // ============================================================
    public static final int MIN_PASSWORD_LENGTH = 6;

    // ============================================================
    // UI / MODEL ATTRIBUTE KEYS
    // ============================================================
    public static final String ATTR_ERROR_MESSAGE   = "errorMessage";
    public static final String ATTR_SUCCESS_MESSAGE = "successMessage";
    public static final String ATTR_FLIGHTS         = "flights";
    public static final String ATTR_BOOKING         = "booking";
    public static final String ATTR_BOOKINGS        = "bookings";
    public static final String ATTR_PASSENGERS      = "passengers";
    public static final String ATTR_FLIGHT          = "flight";

    // ============================================================
    // ERROR MESSAGES
    // ============================================================
    public static final String ERR_PASSWORDS_DO_NOT_MATCH  = "Passwords do not match";
    public static final String ERR_PASSWORD_TOO_SHORT      = "Password must be at least 6 characters";
    public static final String ERR_EMAIL_ALREADY_EXISTS    = "Email already exists. Please login.";
    public static final String ERR_INVALID_CREDENTIALS     = "Invalid email or password";
    public static final String ERR_FLIGHT_NOT_FOUND        = "Flight not found";
    public static final String ERR_BOOKING_NOT_FOUND       = "Booking not found";
    public static final String ERR_NOT_ENOUGH_SEATS        = "Not enough seats available for this flight";
    public static final String ERR_GENERIC                 = "An unexpected error occurred. Please try again.";

    // ============================================================
    // SUCCESS MESSAGES
    // ============================================================
    public static final String MSG_SIGNUP_SUCCESS  = "Account created successfully! Please log in.";
    public static final String MSG_LOGOUT_SUCCESS  = "You have been logged out successfully";
    public static final String MSG_BOOKING_SUCCESS = "Booking confirmed successfully!";
    public static final String MSG_CANCEL_SUCCESS  = "Booking cancelled successfully";
    public static final String MSG_FLIGHT_ADDED    = "Flight added successfully";

    // ============================================================
    // VIEW NAMES (JSP page names returned by controllers)
    // ============================================================
    public static final String VIEW_LOGIN            = "login";
    public static final String VIEW_SIGNUP           = "signup";
    public static final String VIEW_HOME             = "home";
    public static final String VIEW_ERROR            = "error";
    public static final String VIEW_USER_DASHBOARD   = "user-dashboard";
    public static final String VIEW_ADMIN_DASHBOARD  = "admin-dashboard";

    // ============================================================
    // REDIRECT PATHS
    // ============================================================
    public static final String REDIRECT_ADMIN_DASHBOARD = "redirect:/admin/dashboard";
    public static final String REDIRECT_USER_DASHBOARD  = "redirect:/user/dashboard";
    public static final String REDIRECT_LOGIN           = "redirect:/login";
    public static final String REDIRECT_MY_BOOKINGS     = "redirect:/user/my-bookings";
    
 // Code Generated by Sidekick is for learning and experimentation purposes only.
 // ==================== SESSION ATTRIBUTES (Booking) ====================
 public static final String SESSION_SELECTED_FLIGHT = "selectedFlight";
 public static final String SESSION_TRAVEL_DATE = "travelDate";
 public static final String SESSION_JOURNEY_DATE = "journeyDate";
 public static final String SESSION_PASSENGER_COUNT = "passengerCount";

 // ==================== MODEL ATTRIBUTES (Booking) ====================
 public static final String ATTR_BOOKING_FORM_DTO = "bookingFormDTO";
 public static final String ATTR_TRAVEL_DATE = "travelDate";
 public static final String ATTR_PASSENGER_COUNT = "passengerCount";
 public static final String ATTR_FORMATTED_JOURNEY_DATE = "formattedJourneyDate";

 // ==================== VIEW NAMES (Booking) ====================
 public static final String VIEW_BOOKING_FORM = "booking-form";
 public static final String VIEW_PASSENGER_DETAILS = "passenger-details";
 public static final String VIEW_BOOKING_CONFIRMATION = "booking-confirmation";
 public static final String REDIRECT_USER_BOOKINGS = "redirect:/user/bookings";



 // ==================== REDIRECT PATHS (Booking) ====================
 public static final String REDIRECT_FLIGHT_HOME = "redirect:/flight/home";

 // ==================== ERROR/SUCCESS MESSAGES (Booking) ====================
 public static final String ERR_SESSION_EXPIRED = "Session expired. Please search again.";
 public static final String ERR_ONLY_SEATS_AVAILABLE = "Only %d seats available";
 public static final String ERR_FLIGHT_FULLY_BOOKED = "This flight is fully booked";
 public static final String ERR_CREATING_BOOKING = "Error creating booking: ";
 public static final String ERR_CANCELLING_BOOKING = "Error cancelling booking: ";
 public static final String ERR_PROCESSING_REQUEST = "Error processing request: ";
 public static final String ERR_LOADING_FLIGHT = "Error loading flight: ";

 public static final String MSG_BOOKING_CONFIRMED = "Booking confirmed successfully! Booking ID: ";
 public static final String MSG_BOOKING_CANCELLED = "Booking cancelled successfully";
 
 
//==================== MODEL ATTRIBUTES (Flight Search) ====================
public static final String ATTR_SOURCE = "source";
public static final String ATTR_DESTINATION = "destination";
public static final String ATTR_MIN_PRICE = "minPrice";
public static final String ATTR_MAX_PRICE = "maxPrice";
public static final String ATTR_DEPARTURE_TIME_FROM = "departureTimeFrom";
public static final String ATTR_DEPARTURE_TIME_TO = "departureTimeTo";
public static final String ATTR_MESSAGE = "message";

//==================== MESSAGES (Flight Search) ====================
public static final String MSG_NO_FLIGHTS_FOUND = "No flights found matching your search criteria. Try adjusting your filters.";
public static final String MSG_FLIGHTS_FOUND = "Found %d flight(s) matching your criteria.";
public static final String ERR_SEARCHING_FLIGHTS = "An error occurred while searching for flights: ";
public static final String ATTR_FLIGHT_SEARCH_DTO = "flightSearchDTO";

 
//==================== VIEW NAMES (Info Pages) ====================
public static final String VIEW_INFO_ABOUT = "info/about";
public static final String VIEW_INFO_CONTACT = "info/contact";
public static final String VIEW_INFO_PRIVACY = "info/privacy";
public static final String VIEW_INFO_TERMS = "info/terms";

 
//==================== MODEL ATTRIBUTES (Dashboard/User) ====================
public static final String ATTR_TOTAL_BOOKINGS = "totalBookings";
public static final String ATTR_UPCOMING_TRIPS = "upcomingTrips";
public static final String ATTR_COMPLETED_TRIPS = "completedTrips";
public static final String ATTR_UPCOMING_BOOKINGS = "upcomingBookings";

//==================== VIEW NAMES (User Pages) ====================
public static final String VIEW_ADD_PASSENGER = "add-passenger";
public static final String VIEW_MY_BOOKINGS = "my-bookings";
public static final String VIEW_VIEW_TICKETS = "view-tickets";


 
//Add these to the MODEL ATTRIBUTES section:
public static final String ATTR_USER = "user";

 
//==================== ERROR MESSAGES (Service Layer) ====================
public static final String ERROR_FLIGHT_NOT_FOUND = "Flight not found";
public static final String ERROR_BOOKING_CREATE = "Error creating booking: ";
public static final String ERROR_BOOKING_CANCEL = "Error cancelling booking: ";






}
