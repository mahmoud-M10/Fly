package com.example.fly;

import java.util.ArrayList;
import java.util.List;

/**
 * BookingManager - Singleton class to manage bookings across the app
 * Uses Singleton pattern to share booking data between fragments
 */
public class BookingManager {

    // Single instance of BookingManager
    private static BookingManager instance;

    // List to store all bookings
    private List<Booking> bookings;

    // Counter for generating unique booking IDs
    private int bookingIdCounter = 1;

    /**
     * Private constructor - prevents external instantiation
     */
    private BookingManager() {
        bookings = new ArrayList<>();
    }

    /**
     * Get the singleton instance
     * Creates a new instance if one doesn't exist
     */
    public static synchronized BookingManager getInstance() {
        if (instance == null) {
            instance = new BookingManager();
        }
        return instance;
    }

    /**
     * Get all bookings
     */
    public List<Booking> getBookings() {
        return new ArrayList<>(bookings); // Return a copy to prevent external modification
    }

    /**
     * Add a new booking
     * @param flight The flight to book
     * @return The created booking
     */
    public Booking addBooking(Flight flight) {
        Booking booking = new Booking(
                bookingIdCounter++,
                flight,
                "Confirmed",
                getCurrentDate()
        );
        bookings.add(booking);
        return booking;
    }

    /**
     * Remove a booking
     * @param booking The booking to remove
     */
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    /**
     * Remove a booking by ID
     * @param bookingId The ID of the booking to remove
     */
    public void removeBookingById(int bookingId) {
        bookings.removeIf(b -> b.getId() == bookingId);
    }

    /**
     * Get the total number of bookings
     */
    public int getBookingCount() {
        return bookings.size();
    }

    /**
     * Check if a flight is already booked
     */
    public boolean isFlightBooked(int flightId) {
        for (Booking booking : bookings) {
            if (booking.getFlight().getId() == flightId) {
                return true;
            }
        }
        return false;
    }

    /**
     * Clear all bookings (for logout)
     */
    public void clearAllBookings() {
        bookings.clear();
        bookingIdCounter = 1;
    }

    /**
     * Helper method to get current date string
     */
    private String getCurrentDate() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("MMM dd, yyyy", java.util.Locale.getDefault());
        return sdf.format(new java.util.Date());
    }
}
