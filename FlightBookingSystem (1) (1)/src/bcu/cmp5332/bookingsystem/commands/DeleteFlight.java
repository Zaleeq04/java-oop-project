package bcu.cmp5332.bookingsystem.commands;

import bcu.cmp5332.bookingsystem.main.FlightBookingSystemException;
import bcu.cmp5332.bookingsystem.model.Booking;
import bcu.cmp5332.bookingsystem.model.Customer;
import bcu.cmp5332.bookingsystem.model.Flight;
import bcu.cmp5332.bookingsystem.model.FlightBookingSystem;

public class DeleteFlight implements Command {

    private final int flightId;

    public DeleteFlight(int flightId) {
        this.flightId = flightId;
    }
    @Override
    public void execute(FlightBookingSystem flightBookingSystem) throws FlightBookingSystemException {
        Flight flight = flightBookingSystem.getFlightByID(flightId);

        if (flight == null) {
            throw new FlightBookingSystemException("Flight with ID " + flightId + " not found");
        }

        flight.setDeleted(true);

        for (Customer customer : flight.getPassengers()) {
            Booking booking = customer.getBookingByFlightID(flightId);
            booking.cancelBooking();
        }

    }
}
