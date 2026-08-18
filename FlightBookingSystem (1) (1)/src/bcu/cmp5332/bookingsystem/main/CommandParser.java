package bcu.cmp5332.bookingsystem.main;

import bcu.cmp5332.bookingsystem.commands.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;

public class CommandParser {

    public static Command parse(String line) throws IOException, FlightBookingSystemException {
        try {
            String[] parts = line.split(" ", 3);
            String cmd = parts[0];


            if (cmd.equals("addflight")) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Flight Number: ");
                String flighNumber = reader.readLine();
                System.out.print("Origin: ");
                String origin = reader.readLine();
                System.out.print("Destination: ");
                String destination = reader.readLine();
                System.out.println("Flight Capacity: ");
                int capacity = Integer.parseInt(reader.readLine());
                System.out.println("Set price for the flight: ");
                double price = Double.parseDouble(reader.readLine());

                LocalDate departureDate = parseDateWithAttempts(reader);

                return new AddFlight(flighNumber, origin, destination, departureDate, capacity, price);
            } else if (cmd.equals("addcustomer")) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

                System.out.print("Customer Name: ");
                String name = reader.readLine();

                System.out.print("Phone Number: ");
                String phone = reader.readLine();

                System.out.print("Email: ");
                String email = reader.readLine();

                return new AddCustomer(name, phone, email);
            } else if (cmd.equals("loadgui")) {
                return new LoadGUI();
            } else if (parts.length == 1) {
                if (line.equals("listflights")) {
                    return new ListFlights();
                } else if (line.equals("listcustomers")) {
                    return new ListCustomers();
                } else if (line.equals("help")) {
                    return new Help();
                }
            } else if (parts.length == 2) {
                int id = Integer.parseInt(parts[1]);

                if (cmd.equals("showflight")) {
                    return new ShowFlight(id);
                } else if (cmd.equals("showcustomer")) {
                    return new ShowCustomer(id);
                } else if (cmd.equals("deleteflight")) {
                    return new DeleteFlight(id);
                } else if (cmd.equals("deletecustomer")) {
                    return new DeleteCustomer(id);
                }
            } else if (parts.length == 3) {
                if (cmd.equals("addbooking")) {
                    int customerId = Integer.parseInt(parts[1]);
                    int outboundFlightId = Integer.parseInt(parts[2]);
                    int returnFlightId = 0;

                    // ask user if they want to book a return flight
                    System.out.print("Do you want to book a return flight? (y/n): ");
                    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
                    if (reader.readLine().equals("y")) {
                        // ask user for return flight id
                        System.out.print("Enter return flight id:");
                        returnFlightId = Integer.parseInt(reader.readLine());
                    }


                    return new AddBooking(customerId, outboundFlightId, returnFlightId);
                } if (cmd.equals("editbooking")) {
                    int bookingId = Integer.parseInt(parts[1]);
                    int customerId = Integer.parseInt(parts[2]);

                    return new EditBooking(bookingId, customerId);
                } else if (cmd.equals("cancelbooking")) {
                    int customerId = Integer.parseInt(parts[1]);
                    int bookingId = Integer.parseInt(parts[2]);


                    return new CancelBooking(customerId, bookingId);
                }
            }
        } catch (NumberFormatException ex) {

        }

        throw new FlightBookingSystemException("Invalid command.");
    }

    private static LocalDate parseDateWithAttempts(BufferedReader br, int attempts) throws IOException, FlightBookingSystemException {
        if (attempts < 1) {
            throw new IllegalArgumentException("Number of attempts should be higher that 0");
        }
        while (attempts > 0) {
            attempts--;
            System.out.print("Departure Date (\"YYYY-MM-DD\" format): ");
            try {
                LocalDate departureDate = LocalDate.parse(br.readLine());
                return departureDate;
            } catch (DateTimeParseException dtpe) {
                System.out.println("Date must be in YYYY-MM-DD format. " + attempts + " attempts remaining...");
            }
        }

        throw new FlightBookingSystemException("Incorrect departure date provided. Cannot create flight.");
    }

    private static LocalDate parseDateWithAttempts(BufferedReader br) throws IOException, FlightBookingSystemException {
        return parseDateWithAttempts(br, 3);
    }
}
