package bcu.cmp5332.bookingsystem.model;

import bcu.cmp5332.bookingsystem.main.FlightBookingSystemException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Flight {


    private int id;
    private String flightNumber;
    private String origin;
    private String destination;
    private LocalDate departureDate;
    private final int capacity;
    private final double price;

    private boolean deleted = false;

    private final Set<Customer> passengers;

    public Flight(int id, String flightNumber, String origin, String destination, LocalDate departureDate, int capacity, double price) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.departureDate = departureDate;
        this.capacity = capacity;
        this.price = price;

        passengers = new HashSet<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(LocalDate departureDate) {
        this.departureDate = departureDate;
    }

    public List<Customer> getPassengers() {
        return new ArrayList<>(passengers);
    }
    public void addPassenger(Customer passenger) {
        passengers.add(passenger);
    }
    public void removePassenger(Customer customer) {
        passengers.remove(customer);
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPrice() {
        return price;
    }

    public String getDetailsShort() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/YYYY");
        return "Flight #" + id + " - " + flightNumber + " - " + origin + " to "
                + destination + " on " + departureDate.format(dtf) + " - Capacity: " + passengers.size() + "/" + capacity + " - Price: £" + price;
    }

    // Get flight information with passenger list
    public String getDetailsLong() {
        String details = "Flight #" + id + " - " + flightNumber;
        details += " - " + origin + " to " + destination + " on " + departureDate + "\n";
        details += "Capacity: " + capacity + "\n";
        details += "Passenger count: " + passengers.size() + "\n";
        details += "Price: £" + price + "\n";

        if (passengers.isEmpty()) {
            details += "No passengers on this flight.";
        } else {
            details += "Passengers on this flight:\n";
            for (Customer passenger : passengers) {
                details += passenger.getDetailsShort() + "\n";
            }
        }

        return details;
    }


    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}
