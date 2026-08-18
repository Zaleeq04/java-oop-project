package bcu.cmp5332.bookingsystem.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the flight booking system.
 * A customer can have multiple bookings and includes personal and contact details.
 */
public class Customer {

    private int id;
    private String name;
    private String phone;
    private String email;
    private boolean deleted = false;
    private final List<Booking> bookings = new ArrayList<>();

    /**
     * Constructs a new customer with the specified details.
     *
     * @param id    the unique ID of the customer
     * @param name  the name of the customer
     * @param phone the phone number of the customer
     * @param email the email address of the customer
     */
    public Customer(int id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    /**
     * Gets the ID of the customer.
     *
     * @return the customer ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the phone number of the customer.
     *
     * @return the phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets the phone number of the customer.
     *
     * @param phone the new phone number
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Gets the name of the customer.
     *
     * @return the customer name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the customer.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a booking to the customer's list of bookings.
     *
     * @param booking the booking to add
     */
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    /**
     * Removes a booking from the customer's list of bookings.
     *
     * @param booking the booking to remove
     */
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }

    /**
     * Gets the list of bookings for the customer.
     *
     * @return the list of bookings
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Gets the email address of the customer.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address of the customer.
     *
     * @param email the new email address
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Finds a booking by flight ID.
     *
     * @param id the flight ID to search for
     * @return the booking associated with the flight, or null if not found
     */
    public Booking getBookingByFlightID(int id) {
        for (Booking booking : bookings) {
            if (booking.getOutboundFlight().getId() == id || booking.getReturnFlight().getId() == id) {
                return booking;
            }
        }
        return null;
    }

    /**
     * Gets a short summary of the customer details.
     *
     * @return a string containing the customer details
     */
    public String getDetailsShort() {
        return "Customer ID: " + id + ", Name: " + name + ", Phone: " + phone + ", Email: " + email;
    }

    /**
     * Gets a detailed summary of the customer details, including bookings.
     *
     * @return a string containing detailed customer information
     */
    public String getDetailsLong() {
        String details = "Customer ID: " + id + "\nName: " + name + "\nPhone: " + phone + "\nEmail: " + email + "\nBookings:\n";
        if (bookings.isEmpty()) {
            details += "No bookings";
        } else {
            for (Booking booking : bookings) {
                details += booking.getDetailsShort() + "\n";
            }
        }
        return details;
    }

    /**
     * Gets a string representation of the customer for storage or display.
     *
     * @return a string representing the customer
     */
    public String toString() {
        return id + "::" + name + "::" + phone;
    }

    /**
     * Checks if the customer is marked as deleted.
     *
     * @return true if the customer is deleted, false otherwise
     */
    public boolean isDeleted() {
        return deleted;
    }

    /**
     * Marks the customer as deleted.
     *
     * @param deleted true to mark the customer as deleted, false otherwise
     */
    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}
