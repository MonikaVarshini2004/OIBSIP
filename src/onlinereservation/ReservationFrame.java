
package onlinereservation;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ReservationFrame extends JFrame {

    // Booking form components
    private JTextField passengerField;
    private JTextField trainNumberField;
    private JTextField trainNameField;
    private JComboBox<String> classBox;
    private JTextField dateField;
    private JTextField sourceField;
    private JTextField destinationField;

    // Cancellation form components
    private JTextField pnrField;
    private JTextArea bookingDetails;
    private JButton cancelButton;

    public ReservationFrame() {

        setTitle("Online Reservation System");
        setSize(650, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Book Ticket", createBookingPanel());
        tabs.addTab("Cancel Ticket", createCancellationPanel());

        add(tabs);

        setVisible(true);
    }

    // Create booking form
    private JPanel createBookingPanel() {

        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 12));

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 35, 25, 35)
        );

        JLabel heading = new JLabel(
                "TRAIN RESERVATION",
                JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        passengerField = new JTextField();

        trainNumberField = new JTextField();

        trainNameField = new JTextField();
        trainNameField.setEditable(false);

        classBox = new JComboBox<>(new String[]{
                "Sleeper",
                "AC 3 Tier",
                "AC 2 Tier",
                "AC First Class",
                "General"
        });

        dateField = new JTextField();
        dateField.setToolTipText("Format: yyyy-MM-dd");

        sourceField = new JTextField();

        destinationField = new JTextField();

        JButton fetchTrainButton = new JButton("Fetch Train");
        JButton bookButton = new JButton("Book Ticket");

        // Heading
        panel.add(heading);
        panel.add(new JLabel(""));

        panel.add(new JLabel("Passenger Name:"));
        panel.add(passengerField);

        panel.add(new JLabel("Train Number:"));
        panel.add(trainNumberField);

        panel.add(new JLabel("Train Name:"));
        panel.add(trainNameField);

        panel.add(new JLabel("Class Type:"));
        panel.add(classBox);

        panel.add(new JLabel("Journey Date (yyyy-MM-dd):"));
        panel.add(dateField);

        panel.add(new JLabel("Source Station:"));
        panel.add(sourceField);

        panel.add(new JLabel("Destination Station:"));
        panel.add(destinationField);

        panel.add(fetchTrainButton);
        panel.add(bookButton);

        // Fetch train when user clicks the button
        fetchTrainButton.addActionListener(e -> fetchTrain());

        // Also allow Enter in the train number field
        trainNumberField.addActionListener(e -> fetchTrain());

        // Book ticket
        bookButton.addActionListener(e -> bookTicket());

        return panel;
    }

    // Fetch train name
    private void fetchTrain() {

        String trainNumberText = trainNumberField.getText().trim();

        if (trainNumberText.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Enter train number.");
            return;
        }

        try {

            int trainNumber = Integer.parseInt(trainNumberText);

            if (trainNumber <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Enter a valid train number.");
                return;
            }

            String trainName = Database.getTrainName(trainNumber);

            if (trainName != null) {

                trainNameField.setText(trainName);

            } else {

                trainNameField.setText("");

                JOptionPane.showMessageDialog(
                        this,
                        "Train not found!",
                        "Invalid Train",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Train number must contain digits only.");
        }
    }

    // Book ticket
    private void bookTicket() {

        String passenger = passengerField.getText().trim();
        String trainText = trainNumberField.getText().trim();
        String trainName = trainNameField.getText().trim();
        String classType = (String) classBox.getSelectedItem();
        String date = dateField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();

        // Validate empty fields
        if (passenger.isEmpty() || trainText.isEmpty()
                || trainName.isEmpty() || date.isEmpty()
                || source.isEmpty() || destination.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please fill in all required fields.");
            return;
        }

        // Validate train number
        int trainNumber;

        try {

            trainNumber = Integer.parseInt(trainText);

            if (trainNumber <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid numeric train number.");
            return;
        }

        // Check whether the entered train number matches the fetched train
        String actualTrainName = Database.getTrainName(trainNumber);

        if (actualTrainName == null || !actualTrainName.equals(trainName)) {

            JOptionPane.showMessageDialog(
                    this, "Please fetch a valid train before booking.");
            return;
        }

        // Validate date
        try {

            LocalDate journeyDate = LocalDate.parse(date);

            if (journeyDate.isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(
                        this, "Journey date cannot be in the past.");
                return;
            }

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                    this, "Enter date in yyyy-MM-dd format.");
            return;
        }

        // Validate source and destination
        if (source.equalsIgnoreCase(destination)) {

            JOptionPane.showMessageDialog(
                    this, "Source and destination cannot be the same.");
            return;
        }

        // Save booking in database
        long pnr = Database.bookTicket(
                passenger,
                trainNumber,
                trainName,
                classType,
                date,
                source,
                destination
        );

        if (pnr != -1) {

            String details = "Booking Successful!\n\n"
                    + "PNR: PNR" + pnr + "\n"
                    + "Passenger: " + passenger + "\n"
                    + "Train: " + trainName + "\n"
                    + "Train Number: " + trainNumber + "\n"
                    + "Class: " + classType + "\n"
                    + "Journey Date: " + date + "\n"
                    + "From: " + source + "\n"
                    + "To: " + destination;

            JOptionPane.showMessageDialog(
                    this,
                    details,
                    "Ticket Confirmation",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearBookingForm();

        } else {

            JOptionPane.showMessageDialog(
                    this, "Booking failed. Please try again.");
        }
    }

    // Clear booking form
    private void clearBookingForm() {

        passengerField.setText("");
        trainNumberField.setText("");
        trainNameField.setText("");
        classBox.setSelectedIndex(0);
        dateField.setText("");
        sourceField.setText("");
        destinationField.setText("");
    }

    // Create cancellation form
    private JPanel createCancellationPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 15));

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 35, 25, 35)
        );

        JPanel topPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        topPanel.add(new JLabel("Enter PNR Number:"));

        pnrField = new JTextField();

        topPanel.add(pnrField);

        JButton fetchButton = new JButton("Fetch Booking");

        cancelButton = new JButton("Cancel Ticket");
        cancelButton.setEnabled(false);

        topPanel.add(fetchButton);
        topPanel.add(cancelButton);

        bookingDetails = new JTextArea();
        bookingDetails.setEditable(false);
        bookingDetails.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(bookingDetails);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        fetchButton.addActionListener(e -> fetchBooking());

        pnrField.addActionListener(e -> fetchBooking());

        cancelButton.addActionListener(e -> cancelTicket());

        return panel;
    }

    // Fetch booking details using PNR
    private void fetchBooking() {

        String pnrText = pnrField.getText().trim();

        // Accept both PNR123 and 123
        if (pnrText.toUpperCase().startsWith("PNR")) {
            pnrText = pnrText.substring(3);
        }

        try {

            long pnr = Long.parseLong(pnrText);

            if (pnr <= 0) {
                throw new NumberFormatException();
            }

            String details = Database.getReservation(pnr);

            if (details != null) {

                bookingDetails.setText(details);
                cancelButton.setEnabled(true);

            } else {

                bookingDetails.setText("No booking found for this PNR.");
                cancelButton.setEnabled(false);
            }

        } catch (NumberFormatException e) {

            bookingDetails.setText("Please enter a valid PNR number.");
            cancelButton.setEnabled(false);
        }
    }

    // Cancel booking after confirmation
    private void cancelTicket() {

        String pnrText = pnrField.getText().trim();

        if (pnrText.toUpperCase().startsWith("PNR")) {
            pnrText = pnrText.substring(3);
        }

        try {

            long pnr = Long.parseLong(pnrText);

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to cancel this ticket?",
                    "Confirm Cancellation",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                boolean cancelled = Database.cancelReservation(pnr);

                if (cancelled) {

                    JOptionPane.showMessageDialog(
                            this, "Ticket cancelled successfully.");

                    pnrField.setText("");
                    bookingDetails.setText("");
                    cancelButton.setEnabled(false);

                } else {

                    JOptionPane.showMessageDialog(
                            this, "Cancellation failed.");
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Invalid PNR number.");
        }
    }
}
