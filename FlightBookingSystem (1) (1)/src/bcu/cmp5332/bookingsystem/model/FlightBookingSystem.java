package bcu.cmp5332.bookingsystem.model;

import bcu.cmp5332.bookingsystem.main.FlightBookingSystemException;
import java.time.LocalDate;
import java.util.*;

/**
 * Represents the flight booking system, managing customers, flights, and system operations.
 */
public class FlightBookingSystem {

    private final LocalDate systemDate = LocalDate.parse("2024-11-11");
    private final Map<Integer, Customer> customers = new TreeMap<>();
    private final Map<Integer, Flight> flights = new TreeMap<>();

    /**
     * Gets the current system date.
     *
     * @return the system date
     */
    public LocalDate getSystemDate() {
        return systemDate;
    }

    /**
     * Retrieves a list of all flights in the system.
     *
     * @return an unmodifiable list of flights
     */
    public List<Flight> getFlights() {
        List<Flight> out = new ArrayList<>(flights.values());
        return Collections.unmodifiableList(out);
    }

    /**
     * Retrieves a flight by its ID.
     *
     * @param id the ID of the flight
     * @return the flight with the specified ID, or null if not found
     */
    public Flight getFlightByID(int id) {
        if (!flights.containsKey(id)) {
            return null;
        }
        return flights.get(id);
    }

    /**
     * Retrieves a customer by their ID.
     *
     * @param id the ID of the customer
     * @return the customer with the specified ID
     * @throws FlightBookingSystemException if the customer is not found
     */
    public Customer getCustomerByID(int id) throws FlightBookingSystemException {
        if (!customers.containsKey(id)) {
            throw new FlightBookingSystemException("There is no customer with that ID.");
        }
        return customers.get(id);
    }

    /**
     * Adds a flight to the system.
     *
     * @param flight the flight to add
     * @throws FlightBookingSystemException if a flight with the same number and departure date already exists
     * @throws IllegalArgumentException     if the flight ID is a duplicate
     */
    public void addFlight(Flight flight) throws FlightBookingSystemException {
        if (flights.containsKey(flight.getId())) {
            throw new IllegalArgumentException("Duplicate flight ID.");
        }
        for (Flight existing : flights.values()) {
            if (existing.getFlightNumber().equals(flight.getFlightNumber())
                && existing.getDepartureDate().isEqual(flight.getDepartureDate())) {
                throw new FlightBookingSystemException("There is a flight with the same "
                        + "number and departure date in the system");
            }
        }
        flights.put(flight.getId(), flight);
    }

    /**
     * Adds a customer to the system.
     *
     * @param customer the customer to add
     */
    public void addCustomer(Customer customer) {
        customers.put(customer.getId(), customer);
    }

    /**
     * Retrieves the map of all customers in the system.
     *
     * @return a map of customers with their IDs as keys
     */
    public Map<Integer, Customer> getCustomers() {
        return customers;
    }
}

