package bcu.cmp5332.bookingsystem.gui;

import bcu.cmp5332.bookingsystem.model.Customer;
import bcu.cmp5332.bookingsystem.model.Flight;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.util.List;

public class ShowFlightPassengers extends JFrame implements ActionListener {

    private final Flight flight;
    private MainWindow mw;
        private JTable table;
        private JScrollPane scrollPane;
        private JButton closeBtn = new JButton("Close");

        public ShowFlightPassengers(MainWindow mw, Flight flight) {
            this.mw = mw;
            this.flight = flight;
            initialize();
        }

        private void initialize() {

            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {

            }

            setTitle("Show Flight Passengers");

            setSize(500, 300);

            List<Customer> customers = flight.getPassengers();

            String[] columnNames = {"ID", "Name", "Phone", "Email"};
            Object[][] data = new Object[customers.size()][4];
            for (int i = 0; i < customers.size(); i++) {
                Customer customer = customers.get(i);
                data[i][0] = customer.getId();
                data[i][1] = customer.getName();
                data[i][2] = customer.getPhone();
                data[i][3] = customer.getEmail();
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
