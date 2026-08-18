package bcu.cmp5332.bookingsystem.commands;

import bcu.cmp5332.bookingsystem.main.FlightBookingSystemException;
import bcu.cmp5332.bookingsystem.model.Booking;
import bcu.cmp5332.bookingsystem.model.Customer;
import bcu.cmp5332.bookingsystem.model.FlightBookingSystem;

/**
 * Command class to delete a customer from the flight booking system.
 */
public class DeleteCustomer implements Command {

    // ID of the customer to be deleted.
    private final int customerId;

    /**
     * Constructor to initialize the customer ID.
     *
     * @param customerId the ID of the customer to delete
     */
    public DeleteCustomer(int customerId) {
        this.customerId = customerId;
    }

    /**
     * Executes the command to delete a customer from the flight booking system.
     *
     * @param flightBookingSystem the flight booking system instance
     * @throws FlightBookingSystemException if the customer cannot be found or an error occurs during deletion
     */
    @Override
    public void execute(FlightBookingSystem flightBookingSystem) throws FlightBookingSystemException {
        // Retrieve the customer by their ID.
        Customer customer = flightBookingSystem.getCustomerByID(customerId);

        // Check if the customer exists; throw an exception if not found.
        if (customer == null) {
            throw new FlightBookingSystemException("Customer with ID " + customerId + " not found");
        }

        // Check if the customer has any active bookings.
        if (!customer.getBookings().isEmpty()) {
            for (Booking booking : customer.getBookings()) {
                // Remove the customer from the outbound flight.
                booking.getOutboundFlight().removePassenger(customer);

                // Remove the customer from the return flight, if applicable.
                if (booking.getReturnFlight() != null) {
                    booking.getReturnFlight().removePassenger(customer);
                }

                // Cancel the booking.
                booking.cancelBooking();
            }
        }

        // Mark the customer as deleted in the system.
        customer.setDeleted(true);

        // Confirm the deletion.
        System.out.println("Customer with ID " + customerId + " has been deleted.");
    }
}

/**
 * Explanation of key concepts:
 *
 * 1. **Command Parser**:
 *    - The CommandParser is responsible for interpreting user input and converting it into a Command object.
 *    - It ensures user commands are correctly mapped to specific actions (e.g., DeleteCustomer).
 *    - Example: Input "deletecustomer 123" might translate into a DeleteCustomer command with the parameter 123.
 *
 * 2. **Override**:
 *    - The `@Override` annotation indicates that a method is overriding a method from its superclass or interface.
 *    - In this case, the `execute` method in `DeleteCustomer` overrides the `execute` method from the `Command` interface.
 *    - This ensures polymorphism, allowing the system to handle various commands dynamically.
 *
 * 3. **Constructor**:
 *    - A constructor is a special method used to initialize objects.
 *    - The `DeleteCustomer` constructor initializes the customer ID to identify which customer to delete.
 *    - It ensures that all necessary data is provided when creating a DeleteCustomer object.
 */
