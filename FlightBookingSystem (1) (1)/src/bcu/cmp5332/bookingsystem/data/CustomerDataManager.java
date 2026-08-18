package bcu.cmp5332.bookingsystem.data;

import bcu.cmp5332.bookingsystem.main.FlightBookingSystemException;
import bcu.cmp5332.bookingsystem.model.Customer;
import bcu.cmp5332.bookingsystem.model.FlightBookingSystem;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Class to manage customer data, including loading and storing customer information.
 */
public class CustomerDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/customers.txt";

    /**
     * Loads customer data from a file into the flight booking system.
     *
     * @param fbs the flight booking system instance
     * @throws IOException                  if there is an error reading the file
     * @throws FlightBookingSystemException if there is an error parsing the file data
     */
    @Override
    public void loadData(FlightBookingSystem fbs) throws IOException, FlightBookingSystemException {
        try (Scanner sc = new Scanner(new File(RESOURCE))) {
            int line_idx = 1;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] properties = line.split(SEPARATOR, -1);
                try {
                    int id = Integer.parseInt(properties[0]);
                    String name = properties[1];
                    String phone = properties[2];
                    String email = properties[3];
                    boolean deleted = properties[4].equals("1");

                    Customer customer = new Customer(id, name, phone, email);
                    fbs.addCustomer(customer);
                    customer.setDeleted(deleted);

                } catch (NumberFormatException ex) {
                    throw new FlightBookingSystemException("Unable to parse customer id " + properties[0] + " on line " + line_idx
                            + "\nError: " + ex);
                }
                line_idx++;

            }
        }
    }

    /**
     * Stores customer data from the flight booking system to a file.
     *
     * @param fbs the flight booking system instance
     * @throws IOException if there is an error writing to the file
     */
    @Override
    public void storeData(FlightBookingSystem fbs) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RESOURCE))) {
            for (Customer customer : fbs.getCustomers().values()) {
                pw.println(customer.getId() + SEPARATOR + customer.getName() + SEPARATOR + customer.getPhone() + SEPARATOR + customer.getEmail() + SEPARATOR + (customer.isDeleted() ? "1" : "0"));
            }
        }
    }

    /**
     * Explanation of key concepts:
     *
     * 1. **Scanner**:
     *    - The `Scanner` class is used for reading data from an input source, such as a file or user input.
     *    - In this code, it reads the customer data line by line from a file.
     *    - It splits each line into properties for processing.
     *
     * 2. **PrintWriter**:
     *    - The `PrintWriter` class is used for writing formatted data to an output stream, such as a file.
     *    - In this code, it writes the customer data in a specific format to a file.
     *
     * Key Difference:
     * - **Scanner** is used for reading and parsing input, while **PrintWriter** is used for writing output in a formatted manner.
     */
}