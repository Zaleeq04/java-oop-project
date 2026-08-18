package bcu.cmp5332.bookingsystem.model;

import java.time.LocalDate;

/**
 * Represents a booking in the flight booking system.
 * A booking associates a customer with an outbound and optionally a return flight, along with other details.
 */
public class Booking {
	//inheritance, interfaces, pillars of OOP, encapulation, 

    private Flight outboundFlight;
    private Flight returnFlight;
    private Customer customer;
    private LocalDate bookingDate;
    private boolean cancelled = false;

    /**
     * Constructs a new booking with the specified details.
     *
     * @param customer        the customer making the booking
     * @param outboundFlight  the outbound flight for the booking
     * @param returnFlight    the return flight for the booking, or null if not applicable
     * @param bookingDate     the date the booking was made
     */
    public Booking(Customer customer, Flight outboundFlight, Flight returnFlight, LocalDate bookingDate) {
        this.customer = customer;
        this.outboundFlight = outboundFlight;
        this.returnFlight = returnFlight;
        this.bookingDate = bookingDate;
    }

    /**
     * Gets the customer associated with this booking.
     *
     * @return the customer
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer for this booking.
     *
     * @param customer the new customer
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Gets the outbound flight associated with this booking.
     *
     * @return the outbound flight
     */
    public Flight getOutboundFlight() {
        return outboundFlight;
    }

    /**
     * Gets the return flight associated with this booking, or null if not applicable.
     *
     * @return the return flight, or null
     */
    public Flight getReturnFlight() {
        return returnFlight;
    }

    /**
     * Sets the outbound flight for this booking.
     *
     * @param outboundFlight the new outbound flight
     */
    public void setOutboundFlight(Flight outboundFlight) {
        this.outboundFlight = outboundFlight;
    }

    /**
     * Sets the return flight for this booking.
     *
     * @param returnFlight the new return flight
     */
    public void setReturnFlight(Flight returnFlight) {
        this.returnFlight = returnFlight;
    }

    /**
     * Gets the booking date.
     *
     * @return the booking date
     */
    public LocalDate getBookingDate() {
        return bookingDate;
    }

    /**
     * Checks whether the booking is cancelled.
     *
     * @return true if the booking is cancelled, false otherwise
     */
    public boolean isCancelled() {
        return cancelled;
    }

    /**
     * Cancels the booking, marking it as cancelled.
     */
    public void cancelBooking() {
        this.cancelled = true;
    }

    /**
     * Sets the booking date.
     *
     * @param bookingDate the new booking date
     */
    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    /**
     * Gets a short summary of the booking details.
     *
     * @return a string containing the booking details
     */
    public String getDetailsShort() {
        String details = "Booking ID: " + customer.getId() + " - customer: " + customer.getName() + " - outbound flight: " + outboundFlight.getFlightNumber();
        if (returnFlight != null) {
            details += " - return flight: " + returnFlight.getFlightNumber();
        }

        details += " - booking date: " + bookingDate + " - status: " + (cancelled ? "cancelled" : "active");

        return details;
    }
}
