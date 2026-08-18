package bcu.cmp5332.bookingsystem.commands;

import bcu.cmp5332.bookingsystem.main.FlightBookingSystemException;
import bcu.cmp5332.bookingsystem.model.Booking;
import bcu.cmp5332.bookingsystem.model.Customer;
import bcu.cmp5332.bookingsystem.model.Flight;
import bcu.cmp5332.bookingsystem.model.FlightBookingSystem;

import java.awt.print.Book;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.function.BiPredicate;

public class EditBooking implements Command {

    private final int customerId;
    private final int flightId;


    public EditBooking(int customerId, int flightId) {
        this.customerId = customerId;
        this.flightId = flightId;
    }

    @Override
    public void execute(FlightBookingSystem flightBookingSystem) throws FlightBookingSystemException {
        Customer customer = flightBookingSystem.getCustomerByID(customerId);

        if (customer == null) {
            throw new FlightBookingSystemException("Customer with ID " + customerId + " not found");
        }
        Booking booking = customer.getBookingByFlightID(flightId);

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        // ask to change outbound flight
        System.out.println("Do you want to change the outbound flight? (y/n)");
        try {
            String changeOutbound = reader.readLine();

            if (changeOutbound.equalsIgnoreCase("y")) {
                System.out.println("Enter the new outbound flight ID: ");
                while (true) {
                    try {
                        int newOutboundFlightId = Integer.parseInt(reader.readLine());
                        Flight newOutboundFlight = flightBookingSystem.getFlightByID(newOutboundFlightId);
                        if (newOutboundFlight == null) {
                            System.out.println("Flight with ID " + newOutboundFlightId + " not found");
                        } else {
                            if (newOutboundFlight.getPassengers().size() >= newOutboundFlight.getCapacity()) {
                                System.out.println("Flight is full");
                            } else {
                                booking.getReturnFlight().removePassenger(customer);
                            }
                            booking.setOutboundFlight(newOutboundFlight);
                            System.out.println("Outbound flight changed successfully");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid flight ID");
                    }
                }
            }
        } catch (Exception e) {
            throw new FlightBookingSystemException("Error while changing outbound flight: " + e.getMessage());
        }

        // ask to change return flight
        System.out.println("Do you want to change the return flight? (y/n)");
        try {
            String changeReturn = reader.readLine();

            if (changeReturn.equalsIgnoreCase("y")) {
                System.out.println("Enter the new return flight ID: ");
                while (true) {
                    try {
                        int newReturnFlightId = Integer.parseInt(reader.readLine());
                        Flight newReturnFlight = flightBookingSystem.getFlightByID(newReturnFlightId);
                        if (newReturnFlight == null) {
                            System.out.println("Flight with ID " + newReturnFlightId + " not found");
                        } else {
                            if (newReturnFlight.getPassengers().size() >= newReturnFlight.getCapacity()) {
                                System.out.println("Flight is full");
                            } else {
                                if (booking.getReturnFlight() != null) {
                                    booking.getReturnFlight().removePassenger(customer);
                                }
                            }
                            booking.setReturnFlight(newReturnFlight);
                            System.out.println("Return flight changed successfully");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid flight ID");
                    }
                }
            }
        } catch (Exception e) {
            throw new FlightBookingSystemException("Error while changing return flight: " + e.getMessage());
        }

        // ask to cancel booking
        System.out.println("Do you want to cancel the booking? (y/n)");
        try {
            String cancelBooking = reader.readLine();

            if (cancelBooking.equalsIgnoreCase("y")) {
                booking.cancelBooking();
                System.out.println("Booking cancelled successfully");
            }
        } catch (Exception e) {
            throw new FlightBookingSystemException("Error while cancelling booking: " + e.getMessage());
        }
    }
}
