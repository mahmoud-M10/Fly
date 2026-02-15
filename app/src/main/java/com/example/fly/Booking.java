package com.example.fly;

/**
 * Booking Model Class
 * Represents a booked flight
 * Used in BookingsFragment to display user's bookings
 */
public class Booking {

    // Booking ID - unique identifier
    private int id;

    // The flight that was booked
    private Flight flight;

    // Booking status (e.g., "Confirmed", "Cancelled")
    private String status;

    // Booking date (when the booking was made)
    private String bookingDate;

    /**
     * Constructor to create a new Booking object
     */
    public Booking(int id, Flight flight, String status, String bookingDate) {
        this.id = id;
        this.flight = flight;
        this.status = status;
        this.bookingDate = bookingDate;
    }

    // ===== GETTER METHODS =====

    public int getId() {
        return id;
    }

    public Flight getFlight() {
        return flight;
    }

    public String getStatus() {
        return status;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    // ===== SETTER METHODS =====

    public void setId(int id) {
        this.id = id;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }
}
