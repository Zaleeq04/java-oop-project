package bcu.cmp5332.bookingsystem.main;

import bcu.cmp5332.bookingsystem.data.FlightBookingSystemData;
import bcu.cmp5332.bookingsystem.commands.Command;
import bcu.cmp5332.bookingsystem.model.FlightBookingSystem;

import java.io.*;

/**
 * Main class to run the Flight Booking System.
 */
public class Main {

    /**
     * Entry point of the application.
     *
     * @param args command-line arguments (not used)
     * @throws IOException                  if there is an issue reading or writing data
     * @throws FlightBookingSystemException if there is an error in the flight booking system
     */
    public static void main(String[] args) throws IOException, FlightBookingSystemException {

        // Load the flight booking system data.
        FlightBookingSystem fbs = FlightBookingSystemData.load();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Flight Booking System");
        System.out.println("Enter 'help' to see a list of available commands.");

        while (true) {
            // Prompt user for input.
            System.out.print("> ");
            String line = br.readLine();

            // Exit the system if the user types 'exit'.
            if (line.equals("exit")) {
                break;
            }

            try {
                // Parse the input command and execute it.
                Command command = CommandParser.parse(line);
                command.execute(fbs);

                // Save changes to the system data.
                FlightBookingSystemData.store(fbs);
            } catch (FlightBookingSystemException ex) {
                // Handle flight booking system exceptions.
                System.out.println(ex.getMessage());

            } catch (IOException ex) {
                // Handle data saving errors and roll back changes.
                System.out.println("Error saving data: " + ex.getMessage());
                System.out.println("Rolling back changes.");
                fbs = FlightBookingSystemData.load();
            }
        }

        // Exit the application.
        System.exit(0);
    }
}
