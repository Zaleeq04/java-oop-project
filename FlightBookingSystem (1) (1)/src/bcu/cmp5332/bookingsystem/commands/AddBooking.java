package bcu.cmp5332.bookingsystem.commands;

import bcu.cmp5332.bookingsystem.main.FlightBookingSystemException;
import bcu.cmp5332.bookingsystem.model.Booking;
import bcu.cmp5332.bookingsystem.model.Customer;
import bcu.cmp5332.bookingsystem.model.Flight;
import bcu.cmp5332.bookingsystem.model.FlightBookingSystem;

/**
 * Command class to add a booking for a customer to a flight booking system.
 */
public class AddBooking implements Command {

    // IDs for the customer, outbound flight, and optional return flight.
    private final int customerId;
    private final int outboundFlightId;
    private final int returnFlightId;

    /**
     * Constructor to initialize the booking details.
     *
     * @param customerId        the ID of the customer making the booking
     * @param outboundFlightId  the ID of the outbound flight
     * @param returnFlightId    the ID of the return flight (optional, can be 0 or negative if not applicable)
     */
    public AddBooking(int customerId, int outboundFlightId, int returnFlightId) {
        this.customerId = customerId;
        this.outboundFlightId = outboundFlightId;
        this.returnFlightId = returnFlightId;
    }

    /**
     * Executes the booking command, adding the customer to the specified flights if all conditions are met.
     *
     * @param flightBookingSystem the flight booking system instance to apply the booking
     * @throws FlightBookingSystemException if any validation or booking process fails
     */
    @Override
    public void execute(FlightBookingSystem flightBookingSystem) throws FlightBookingSystemException {
        // Retrieve the customer by their ID.
        Customer customer = flightBookingSystem.getCustomerByID(customerId);

        // Check if the customer exists; throw an exception if not found.
        if (customer == null) {
            throw new FlightBookingSystemException("Customer with ID " + customerId + " not found");
        }

        // Retrieve the outbound flight by its ID.
        Flight outboundFlight = flightBookingSystem.getFlightByID(outboundFlightId);

        // Check if the outbound flight exists; throw an exception if not found.
        if (outboundFlight == null) {
            throw new FlightBookingSystemException("Flight with ID " + outboundFlightId + " not found");
        }

        // Check if the customer is already booked on the outbound flight.
        if (outboundFlight.getPassengers().contains(customer)) {
            throw new FlightBookingSystemException("Customer with ID " + customerId + " is already booked on this flight");
        }

        // Check if the outbound flight has reached its capacity.
        if (outboundFlight.getPassengers().size() >= outboundFlight.getCapacity()) {
            throw new FlightBookingSystemException("Flight is full");
        }

        // Retrieve the return flight by its ID (if provided).
        Flight returnFlight = flightBookingSystem.getFlightByID(returnFlightId);

        if (returnFlight != null) {
            // Check if the customer is already booked on the return flight.
            if (returnFlight.getPassengers().contains(customer)) {
                throw new FlightBookingSystemException("Customer with ID " + customerId + " is already booked on this flight");
            }

            // Check if the return flight has reached its capacity.
            if (returnFlight.getPassengers().size() >= returnFlight.getCapacity()) {
                throw new FlightBookingSystemException("Flight is full");
            }
        }

        // Add the customer to the outbound flight's passenger list.
        outboundFlight.addPassenger(customer);

        // Create a new booking object with the relevant details.
        Booking booking = new Booking(customer, outboundFlight, returnFlight, flightBookingSystem.getSystemDate());

        // Add the booking to the customer's list of bookings.
        customer.addBooking(booking);
    }
}

