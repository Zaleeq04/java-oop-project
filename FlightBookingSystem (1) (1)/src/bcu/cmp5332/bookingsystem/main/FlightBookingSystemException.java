package bcu.cmp5332.bookingsystem.main;

/**
 * FlightBookingSystemException is a custom exception class that extends the {@link Exception} class.
 * <p>
 * This exception is specifically designed to handle errors and invalid commands within the Flight Booking System.
 * By creating a custom exception, it allows for better clarity and handling of domain-specific issues.
 * </p>
 * <p>
 * Example Usage:
 * <pre>
 *     if (customer == null) {
 *         throw new FlightBookingSystemException("Customer not found.");
 *     }
 * </pre>
 * </p>
 */
public class FlightBookingSystemException extends Exception {

    /**
     * Constructs a new FlightBookingSystemException with the specified detail message.
     *
     * @param message the detail message, which provides more information about the cause of the exception.
     */
    public FlightBookingSystemException(String message) {
        super(message);
    }
}
