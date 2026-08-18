package bcu.cmp5332.bookingsystem.commands;

import bcu.cmp5332.bookingsystem.main.FlightBookingSystemException;
import bcu.cmp5332.bookingsystem.model.Flight;
import bcu.cmp5332.bookingsystem.model.FlightBookingSystem;
import java.time.LocalDate;

/**
 * Command class to add a new flight to the flight booking system.
 */
public class AddFlight implements Command {

    // Flight details
    private final String flightNumber;
    private final String origin;
    private final String destination;
    private final LocalDate departureDate;
    private final int capacity;
    private final double price;

    /**
     * Constructor to initialize flight details.
     *
     * @param flightNumber   the flight number
     * @param origin         the origin of the flight
     * @param destination    the destination of the flight
     * @param departureDate  the departure date of the flight
     * @param capacity       the capacity of the flight
     * @param price          the price per seat on the flight
     */
    public AddFlight(String flightNumber, String origin, String destination, LocalDate departureDate, int capacity, double price) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.departureDate = departureDate;
        this.capacity = capacity;
        this.price = price;
    }

    /**
     * Executes the command to add a flight to the flight booking system.
     *
     * @param flightBookingSystem the flight booking system instance
     * @throws FlightBookingSystemException if there is an issue adding the flight
     */
    @Override
    public void execute(FlightBookingSystem flightBookingSystem) throws FlightBookingSystemException {
        // Determine the next available flight ID.
        int maxId = 0;
        if (flightBookingSystem.getFlights().size() > 0) {
            int lastIndex = flightBookingSystem.getFlights().size() - 1;
            maxId = flightBookingSystem.getFlights().get(lastIndex).getId();
        }

        // Create a new flight object.
        Flight flight = new Flight(++maxId, flightNumber, origin, destination, departureDate, capacity, price);

        // Add the new flight to the system.
        flightBookingSystem.addFlight(flight);

        // Confirm the addition of the flight.
        System.out.println("Flight #" + flight.getId() + " added.");
    }
}

/**
 * Explanation of key concepts:
 *
 * 1. **Command Parser**:
 *    - The CommandParser is responsible for interpreting user input (usually a string) and converting it into a Command object.
 *    - It ensures that user commands are validated and correctly mapped to specific actions (e.g., AddFlight, AddCustomer).
 *    - Example: Input "addflight 123 London Paris 2025-01-01 200 150.0" might translate into an AddFlight command with the respective parameters.
 *
 * 2. **Override**:
 *    - The `@Override` annotation indicates that a method is overriding a method from its superclass or interface.
 *    - In this case, the `execute` method in `AddFlight` overrides the `execute` method from the `Command` interface.
 *    - This ensures polymorphism, allowing the system to call the execute method regardless of the specific command.
 *
 * 3. **Constructor**:
 *    - A constructor is a special method used to initialize objects.
 *    - The `AddFlight` constructor initializes the flight details (flight number, origin, destination, departure date, capacity, and price).
 *    - It ensures that all necessary data is provided when creating an AddFlight object.
 */  
