package bcu.cmp5332.bookingsystem.gui;

import bcu.cmp5332.bookingsystem.model.Booking;
import bcu.cmp5332.bookingsystem.model.Customer;
import bcu.cmp5332.bookingsystem.model.Flight;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.util.List;

public class ShowCustomerBookings extends JFrame implements ActionListener  {


    private final Customer customer;
    private MainWindow mw;
    private JTable table;
    private JScrollPane scrollPane;
    private JButton closeBtn = new JButton("Close");

    public ShowCustomerBookings(MainWindow mw, Customer customer) {
        this.mw = mw;
        this.customer = customer;
        initialize();
    }

    private void initialize() {
        setTitle("Show Flight Passengers");

        setSize(500, 300);

        List<Booking> bookings = customer.getBookings();

        String[] columnNames = {"Outbound Flight", "Return Flight", "Booking Date", "status"};
        Object[][] data = new Object[bookings.size()][5];

        for (int i = 0; i < bookings.size(); i++) {
            Booking booking = bookings.get(i);
            Flight outboundFlight = booking.getOutboundFlight();
            Flight returnFlight = booking.getReturnFlight();
            data[i][0] = outboundFlight.getFlightNumber();
            data[i][1] = returnFlight.getFlightNumber();
            data[i][2] = booking.getBookingDate();
            data[i][3] = booking.isCancelled() ? "Cancelled" : "Active";
        }

        table = new JTable(data, columnNames);
        scrollPane = new JScrollPane(table);
        add(scrollPane);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(closeBtn);
        add(bottomPanel, "South");

        closeBtn.addActionListener(this);
    }

    public void display() {
        setVisible(true);
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        if (e.getSource() == closeBtn) {
            this.dispose();
        }
    }
}
