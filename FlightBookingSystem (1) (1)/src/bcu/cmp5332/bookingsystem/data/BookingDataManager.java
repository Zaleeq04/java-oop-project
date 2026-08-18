package bcu.cmp5332.bookingsystem.data;

import bcu.cmp5332.bookingsystem.main.FlightBookingSystemException;
import bcu.cmp5332.bookingsystem.model.Booking;
import bcu.cmp5332.bookingsystem.model.Customer;
import bcu.cmp5332.bookingsystem.model.Flight;
import bcu.cmp5332.bookingsystem.model.FlightBookingSystem;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class BookingDataManager implements DataManager {

    public final String RESOURCE = "./resources/data/bookings.txt";

    @Override
    public void loadData(FlightBookingSystem fbs) throws IOException, FlightBookingSystemException {
        Map<Integer, Customer> customers = fbs.getCustomers();


        try (Scanner sc = new Scanner(new File(RESOURCE))) {
            int line_idx = 1;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] properties = line.split(SEPARATOR, -1);
                try {
                    int outboundFlightId = Integer.parseInt(properties[0]);
                    String outboundFlightNumber = properties[1];
                    int returnFlightId = Integer.parseInt(properties[2]);
                    String returnFlightNumber = properties[3];
                    int customerId = Integer.parseInt(properties[4]);
                    LocalDate bookingDate = LocalDate.parse(properties[5]);
                    String cancelled = properties[6];

                    Flight outboundFlight = fbs.getFlightByID(outboundFlightId);
                    if (outboundFlight == null) {
                        throw new FlightBookingSystemException("Flight with ID " + outboundFlightId + " not found on line " + line_idx);
                    }

                    Flight returnFlight = fbs.getFlightByID(returnFlightId);

                    Customer customer = customers.get(customerId);

                    Booking booking = new Booking(customer, outboundFlight, returnFlight, bookingDate);
                    if (cancelled != null && cancelled.equals("true")) {
                        booking.cancelBooking();
                    }

                    customer.addBooking(booking);

                    if (!booking.isCancelled()) {
                        outboundFlight.addPassenger(customer);
                        if (returnFlight != null) {
                            returnFlight.addPassenger(customer);
                        }
                    }
                } catch (NumberFormatException ex) {
                    throw new FlightBookingSystemException("Unable to parse book id " + properties[0] + " on line " + line_idx
                            + "\nError: " + ex);
                }
                line_idx++;
            }
        }
    }

    @Override
    public void storeData(FlightBookingSystem fbs) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
            Map<Integer, Customer> customers = fbs.getCustomers();


            for (Customer customer : customers.values()) {
                List<Booking> bookings = customer.getBookings();
                for (Booking booking : bookings) {
                    out.print(booking.getOutboundFlight().getId() + SEPARATOR);
                    out.print(booking.getOutboundFlight().getFlightNumber() + SEPARATOR);
                    if (booking.getReturnFlight() != null) {
                        out.print(booking.getReturnFlight().getId() + SEPARATOR);
                        out.print(booking.getReturnFlight().getFlightNumber() + SEPARATOR);
                    } else {
                        out.print(0 + SEPARATOR);
                        out.print(null + SEPARATOR);
                    }
                    out.print(booking.getCustomer().getId() + SEPARATOR);
                    out.print(booking.getBookingDate() + SEPARATOR);
                    out.print(booking.isCancelled() + SEPARATOR);
                    out.println();
                }
            }
        }
    }
}
