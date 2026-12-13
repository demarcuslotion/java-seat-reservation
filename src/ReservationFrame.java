import java.util.Scanner;
import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ReservationFrame extends JFrame implements ActionListener {

        private Seat[][] seats = new Seat[5][6];
        private JButton[][] seatButtons = new JButton[5][6];
        private Seat selectedSeat;

        private JTextField customerNameField;
        private JTextField searchField;

        private JButton reserveButton;
        private JButton cancelButton;
        private JButton searchButton;

        private JLabel seatDetailsLabel;
        private JLabel summaryLabel;

        private JTextArea searchResultsArea;


        public ReservationFrame() {
                setTitle("Seat Reservation System");

                initializeSeats();
                loadReservations();
                createGUI();
                refreshGUI();
        }


        private void initializeSeats() {
                for (int row = 0; row < 5; row++) {
                        for (int col = 0; col < 6; col++) {

                                String seatNumber = (row + 1) + "" + (char) ('A' + col);
                                String category;
                                double price;

                                if (row < 2) {
                                        category = "Premium";
                                        price = 25.0;
                                } else if (row < 4) {
                                        category = "Standard";
                                        price = 18.0;
                                } else {
                                        category = "Economy";
                                        price = 12.0;
                                }

                                seats[row][col] = new Seat(seatNumber, category, price);
                        }
                }
        }


        private void createGUI() {
                setLayout(new GridBagLayout());

                GridBagConstraints positionConst = new GridBagConstraints();
                positionConst.insets = new Insets(5, 5, 5, 5);

                for (int row = 0; row < 5; row++) {
                        for (int col = 0; col < 6; col++) {
                                seatButtons[row][col] = new JButton(seats[row][col].getSeatNumber());

                                seatButtons[row][col].addActionListener(this);

                                positionConst.gridx = col;
                                positionConst.gridy = row;

                                add(seatButtons[row][col], positionConst);
                        }
                }

                seatDetailsLabel = new JLabel("Selected seat: None");

                customerNameField = new JTextField(15);
                searchField = new JTextField(15);

                reserveButton = new JButton("Reserve");
                cancelButton = new JButton("Cancel");
                searchButton = new JButton("Search");

                searchResultsArea = new JTextArea(5, 30);
                searchResultsArea.setEditable(false);

                summaryLabel = new JLabel("Reservation Summary");

                reserveButton.addActionListener(this);
                cancelButton.addActionListener(this);
                searchButton.addActionListener(this);


                positionConst.gridx = 0;
                positionConst.gridy = 5;
                positionConst.gridwidth = 6;
                add(seatDetailsLabel, positionConst);

                positionConst.gridx = 0;
                positionConst.gridy = 6;
                positionConst.gridwidth = 2;
                add(new JLabel("Customer Name:"), positionConst);

                positionConst.gridx = 2;
                positionConst.gridwidth = 4;
                add(customerNameField, positionConst);

                positionConst.gridx = 0;
                positionConst.gridy = 7;
                positionConst.gridwidth = 3;
                add(reserveButton, positionConst);

                positionConst.gridx = 3;
                add(cancelButton, positionConst);

                positionConst.gridx = 0;
                positionConst.gridy = 8;
                positionConst.gridwidth = 6;
                add(new JLabel("Search by seat or customer:"), positionConst);

                positionConst.gridx = 0;
                positionConst.gridy = 9;
                positionConst.gridwidth = 4;
                add(searchField, positionConst);

                positionConst.gridx = 4;
                positionConst.gridwidth = 2;
                add(searchButton, positionConst);

                positionConst.gridx = 0;
                positionConst.gridy = 10;
                positionConst.gridwidth = 6;
                add(new JScrollPane(searchResultsArea), positionConst);

                positionConst.gridx = 0;
                positionConst.gridy = 11;
                positionConst.gridwidth = 6;
                add(summaryLabel, positionConst);

                positionConst.gridx = 0;
                positionConst.gridy = 12;
                positionConst.gridwidth = 6;
                add(new JLabel("A = Available | R = Reserved"), positionConst);
        }


        @Override
        public void actionPerformed(ActionEvent event) {

                if (event.getSource() == reserveButton) {
                        reserveSeat();
                        return;
                }

                if (event.getSource() == cancelButton) {
                        cancelReservation();
                        return;
                }

                if (event.getSource() == searchButton) {
                        searchReservation();
                        return;
                }

                for (int row = 0; row < 5; row++) {
                        for (int col = 0; col < 6; col++) {
                                if (event.getSource() == seatButtons[row][col]) {
                                        selectedSeat = seats[row][col];
                                        updateSeatDetails();
                                        return;
                                }
                        }
                }
        }


        private void refreshGUI() {
                for (int row = 0; row < 5; row++) {
                        for (int col = 0; col < 6; col++) {
                                if (seats[row][col].isReserved()) {
                                        seatButtons[row][col].setBackground(Color.RED);
                                        seatButtons[row][col].setText(
                                                seats[row][col].getSeatNumber() + " (R)");
                                } else {
                                        seatButtons[row][col].setBackground(Color.GREEN);
                                        seatButtons[row][col].setText(
                                                seats[row][col].getSeatNumber() + " (A)");
                                }
                        }
                }

                updateSummary();
                updateSeatDetails();
        }

        private void updateSeatDetails() {
                if (selectedSeat != null) {
                        seatDetailsLabel.setText(
                                "Selected seat: " + selectedSeat.getSeatNumber()
                                        + " | " + selectedSeat.getCategory()
                                        + " | $" + String.format("%.2f", selectedSeat.getPrice())
                                        + " | " + (selectedSeat.isReserved() ? "Reserved" : "Available")
                        );
                }
        }

        private void reserveSeat() {
                if (selectedSeat == null) {
                        JOptionPane.showMessageDialog(this, "Please select a seat.");
                        return;
                }

                if (selectedSeat.isReserved()) {
                        JOptionPane.showMessageDialog(this, "This seat is already reserved.");
                        return;
                }

                String customerName = customerNameField.getText().trim();

                if (customerName.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Please enter a customer name.");
                        return;
                }

                if (customerName.contains(",")) {
                        JOptionPane.showMessageDialog(this, "Customer name cannot contain commas.");
                        return;
                }

                selectedSeat.reserve(customerName);
                refreshGUI();
                saveReservations();
        }


        private void cancelReservation() {
                if (selectedSeat == null) {
                        JOptionPane.showMessageDialog(this, "Please select a seat.");
                        return;
                }

                if (!selectedSeat.isReserved()) {
                        JOptionPane.showMessageDialog(this, "This seat is not reserved.");
                        return;
                }

                selectedSeat.cancelReservation();

                refreshGUI();
                saveReservations();
        }


        private void searchReservation() {
                String search = searchField.getText().trim();

                if (search.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Please enter a seat number or customer name.");
                        return;
                }

                searchResultsArea.setText("");
                boolean found = false;

                for (int row = 0; row < 5; row++) {
                        for (int col = 0; col < 6; col++) {
                                Seat seat = seats[row][col];

                                if (seat.getSeatNumber().equalsIgnoreCase(search)
                                        || seat.getCustomerName().equalsIgnoreCase(search)) {

                                        searchResultsArea.append(
                                                "Seat: " + seat.getSeatNumber()
                                                        + "\nCustomer: " + seat.getCustomerName()
                                                        + "\nCategory: " + seat.getCategory()
                                                        + "\nPrice: $" + seat.getPrice()
                                                        + "\nStatus: " + (seat.isReserved() ? "Reserved" : "Available")
                                                        + "\n\n"
                                        );

                                        found = true;
                                }
                        }
                }

                if (!found) {
                        searchResultsArea.setText("No matching reservation found.");
                }
        }


        private void updateSummary() {
                int totalSeats = 0;
                int reservedSeats = 0;
                int availableSeats = 0;

                int premiumReservations = 0;
                int standardReservations = 0;
                int economyReservations = 0;

                double totalRevenue = 0.0;

                for (int row = 0; row < 5; row++) {
                        for (int col = 0; col < 6; col++) {
                                Seat seat = seats[row][col];

                                totalSeats++;

                                if (seat.isReserved()) {
                                        reservedSeats++;
                                        totalRevenue += seat.getPrice();

                                        if (seat.getCategory().equals("Premium")) {
                                                premiumReservations++;
                                        } else if (seat.getCategory().equals("Standard")) {
                                                standardReservations++;
                                        } else {
                                                economyReservations++;
                                        }
                                } else {
                                        availableSeats++;
                                }
                        }
                }

                summaryLabel.setText(
                        "<html>Reservation Summary<br>"
                                + "Total Seats: " + totalSeats + "<br>"
                                + "Reserved Seats: " + reservedSeats + "<br>"
                                + "Available Seats: " + availableSeats + "<br>"
                                + "Total Revenue: $" + String.format("%.2f", totalRevenue) + "<br>"
                                + "Premium Reservations: " + premiumReservations + "<br>"
                                + "Standard Reservations: " + standardReservations + "<br>"
                                + "Economy Reservations: " + economyReservations
                                + "</html>"
                );
        }


        private void saveReservations() {
                try {
                        PrintWriter writer = new PrintWriter("data/reservations.txt");

                        for (int row = 0; row < 5; row++) {
                                for (int col = 0; col < 6; col++) {
                                        Seat seat = seats[row][col];

                                        if (seat.isReserved()) {
                                                writer.println(seat.getSeatNumber()
                                                        + "," + seat.getCustomerName());
                                        }
                                }
                        }

                        writer.close();

                        if (writer.checkError()) {
                                JOptionPane.showMessageDialog(this,
                                        "Error saving reservations.");
                        }

                } catch (IOException e) {
                        JOptionPane.showMessageDialog(this,
                                "Error saving reservations.");
                }
        }


        private void loadReservations() {
                File file = new File("data/reservations.txt");

                if (!file.exists()) {
                        return;
                }

                try {
                        Scanner scanner = new Scanner(file);
                        boolean invalidRecord = false;

                        while (scanner.hasNextLine()) {
                                String line = scanner.nextLine();
                                String[] parts = line.split(",", -1);

                                if (parts.length != 2 || parts[1].trim().isEmpty()) {
                                        invalidRecord = true;
                                        continue;
                                }

                                String seatNumber = parts[0].trim();
                                String customerName = parts[1].trim();

                                boolean found = false;

                                for (int row = 0; row < 5; row++) {
                                        for (int col = 0; col < 6; col++) {
                                                Seat seat = seats[row][col];

                                                if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)
                                                        && !seat.isReserved()) {
                                                        seat.reserve(customerName);
                                                        found = true;
                                                }
                                        }
                                }

                                if (!found) {
                                        invalidRecord = true;
                                }
                        }

                        if (scanner.ioException() != null) {
                                JOptionPane.showMessageDialog(this,
                                        "Error reading reservations.");
                        }

                        scanner.close();

                        if (invalidRecord) {
                                JOptionPane.showMessageDialog(this,
                                        "Invalid reservation records were skipped.");
                        }

                } catch (IOException e) {
                        JOptionPane.showMessageDialog(this,
                                "Error loading reservations.");
                }
        }


}
