package bcu.cmp5332.bookingsystem.commands;

import bcu.cmp5332.bookingsystem.main.FlightBookingSystemException;
import bcu.cmp5332.bookingsystem.model.Customer;
import bcu.cmp5332.bookingsystem.model.FlightBookingSystem;

import java.util.Map;

public class ListCustomers implements Command {

    @Override
    public void execute(FlightBookingSystem flightBookingSystem) throws FlightBookingSystemException {
        Map<Integer, Customer> customers = flightBookingSystem.getCustomers();
        for (Customer customer : customers.values()) {
            if (!customer.isDeleted()) {
                System.out.println(customer.getDetailsShort());
            }
        }
        System.out.println(customers.size() + " customer(s)");
    }
}
