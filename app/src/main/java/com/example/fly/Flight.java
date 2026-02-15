package com.example.fly;

/**
 * Flight Model Class
 * Represents a flight with all its details
 * Used in HomeFragment to display available flights
 */
public class Flight {

    // Flight ID - unique identifier
    private int id;

    // Airline name (e.g., "Emirates", "Delta")
    private String airline;

    // Departure city name
    private String departureCity;

    // Departure airport code (e.g., "JFK")
    private String departureCode;

    // Arrival city name
    private String arrivalCity;

    // Arrival airport code (e.g., "LHR")
    private String arrivalCode;

    // Flight date
    private String date;

    // Ticket price
    private String price;

    /**
     * Constructor to create a new Flight object
     */
    public Flight(int id, String airline, String departureCity, String departureCode,
                  String arrivalCity, String arrivalCode, String date, String price) {
        this.id = id;
        this.airline = airline;
        this.departureCity = departureCity;
        this.departureCode = departureCode;
        this.arrivalCity = arrivalCity;
        this.arrivalCode = arrivalCode;
        this.date = date;
        this.price = price;
    }

    // ===== GETTER METHODS =====

    public int getId() {
        return id;
    }

    public String getAirline() {
        return airline;
    }

    public String getDepartureCity() {
        return departureCity;
    }

    public String getDepartureCode() {
        return departureCode;
    }

    public String getArrivalCity() {
        return arrivalCity;
    }

    public String getArrivalCode() {
        return arrivalCode;
    }

    public String getDate() {
        return date;
    }

    public String getPrice() {
        return price;
    }

    // ===== SETTER METHODS =====

    public void setId(int id) {
        this.id = id;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public void setDepartureCity(String departureCity) {
        this.departureCity = departureCity;
    }

    public void setDepartureCode(String departureCode) {
        this.departureCode = departureCode;
    }

    public void setArrivalCity(String arrivalCity) {
        this.arrivalCity = arrivalCity;
    }

    public void setArrivalCode(String arrivalCode) {
        this.arrivalCode = arrivalCode;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}
