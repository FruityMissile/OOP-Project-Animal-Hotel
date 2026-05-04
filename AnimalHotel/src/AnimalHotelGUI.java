import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AnimalHotelGUI extends JFrame {
    private JTextField customerNameField;
    private JTextField phoneField;
    private JTextField emailField;

    private JTextField animalNameField;
    private JTextField speciesField;
    private JTextField breedField;
    private JTextField ageField;

    private JTextField roomNumberField;
    private JTextField roomTypeField;
    private JTextField startDateField;
    private JTextField endDateField;

    private JTextField amountField;
    private JComboBox<String> paymentMethodBox;

    private JTextArea outputArea;

    private JButton addCustomerButton;
    private JButton addAnimalButton;
    private JButton createReservationButton;
    private JButton processPaymentButton;
    private JButton clearButton;
    private JButton exitButton;

    private Customer currentCustomer;
    private Animal currentAnimal;
    private Room currentRoom;
    private Reservation currentReservation;
    private Payment currentPayment;
    private Employee employee;

    private int customerIdCounter = 1;
    private int animalIdCounter = 100;
    private int paymentIdCounter = 9000;

    private final Color backgroundColor = new Color(25, 25, 35);
    private final Color panelColor = new Color(38, 38, 55);
    private final Color fieldColor = new Color(55, 55, 75);
    private final Color textColor = Color.YELLOW;
    private final Color borderColor = new Color(90, 90, 120);


    public AnimalHotelGUI() {
        setTitle("Animal Hotel Management System");
        setSize(700, 749);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        employee = new Employee(201, "Front Desk Employee", "Manager");

        buildPanel();

        setVisible(true);
    }
    private void buildPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10,10));


        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 1, 10, 10));

        formPanel.add(createCustomerPanel());
        formPanel.add(createAnimalPanel());
        formPanel.add(createReservationPanel());
        formPanel.add(createPaymentPanel());

        outputArea = new JTextArea(12, 50);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        JPanel bottomPanel = new JPanel();
        clearButton = new JButton("Clear");
        exitButton = new JButton("Exit");

        bottomPanel.add(clearButton);
        bottomPanel.add(exitButton);

        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        addCustomerButton.addActionListener(new AddCustomerListener());
        addAnimalButton.addActionListener(new AddAnimalListener());
        createReservationButton.addActionListener(new CreateReservationListener());
        processPaymentButton.addActionListener(new ProcessPaymentListener());
        clearButton.addActionListener(new ClearListener());
        exitButton.addActionListener(new ExitListener());
    }

    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Customer Information"));

        customerNameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        addCustomerButton = new JButton("Add Customer");

        panel.add(new JLabel("Customer Name:"));
        panel.add(customerNameField);

        panel.add(new JLabel("Phone Number:"));
        panel.add(phoneField);

        panel.add(new JLabel("Email:"));
        panel.add(emailField);

        panel.add(new JLabel(""));
        panel.add(addCustomerButton);

        return panel;
    }

    private JPanel createAnimalPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Animal Information"));

        animalNameField = new JTextField();
        speciesField = new JTextField();
        breedField = new JTextField();
        ageField = new JTextField();
        addAnimalButton = new JButton("Add Animal");

        panel.add(new JLabel("Animal Name:"));
        panel.add(animalNameField);

        panel.add(new JLabel("Species:"));
        panel.add(speciesField);

        panel.add(new JLabel("Breed:"));
        panel.add(breedField);

        panel.add(new JLabel("Age:"));
        panel.add(ageField);

        panel.add(new JLabel(""));
        panel.add(addAnimalButton);

        return panel;
    }

    private JPanel createReservationPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Reservation Information"));

        roomNumberField = new JTextField();
        roomTypeField = new JTextField();
        startDateField = new JTextField();
        endDateField = new JTextField();
        createReservationButton = new JButton("Create Reservation");

        panel.add(new JLabel("Room Number:"));
        panel.add(roomNumberField);

        panel.add(new JLabel("Room Type:"));
        panel.add(roomTypeField);

        panel.add(new JLabel("Start Date:"));
        panel.add(startDateField);

        panel.add(new JLabel("End Date:"));
        panel.add(endDateField);

        panel.add(new JLabel(""));
        panel.add(createReservationButton);

        return panel;
    }

    private JPanel createPaymentPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Payment Information"));

        amountField = new JTextField();

        String[] paymentMethods = {"Cash", "Credit Card", "Debit Card"};
        paymentMethodBox = new JComboBox<>(paymentMethods);

        processPaymentButton = new JButton("Process Payment");

        panel.add(new JLabel("Amount:"));
        panel.add(amountField);

        panel.add(new JLabel("Payment Method:"));
        panel.add(paymentMethodBox);

        panel.add(new JLabel(""));
        panel.add(processPaymentButton);

        return panel;
    }

    private class AddCustomerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String name = customerNameField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Please fill in all customer fields.");
                return;
            }

            currentCustomer = new Customer(customerIdCounter, name, phone, email);
            customerIdCounter++;

            outputArea.setText("Customer added successfully.\n\n");
            outputArea.append(currentCustomer.getCustomerInfo());
        }
    }

    private class AddAnimalListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (currentCustomer == null) {
                JOptionPane.showMessageDialog(null,
                        "Please add a customer first.");
                return;
            }

            String name = animalNameField.getText();
            String species = speciesField.getText();
            String breed = breedField.getText();
            String ageText = ageField.getText();


            if (name.isEmpty() || species.isEmpty() || breed.isEmpty()
                    || ageText.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Please fill in all required animal fields.");
                return;
            }

            int age;

            try {
                age = Integer.parseInt(ageText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Age must be a number.");
                return;
            }

            currentAnimal = new Animal(
                    name,
                    species,
                    breed,
                    age
            );

            animalIdCounter++;

            currentCustomer.addAnimal(currentAnimal);

            outputArea.setText("Animal added successfully.\n\n");
            outputArea.append(currentAnimal.getAnimalInfo());
        }
    }

    private class CreateReservationListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (currentCustomer == null) {
                JOptionPane.showMessageDialog(null,
                        "Please add a customer first.");
                return;
            }

            if (currentAnimal == null) {
                JOptionPane.showMessageDialog(null,
                        "Please add an animal first.");
                return;
            }

            String roomNumberText = roomNumberField.getText();
            String roomType = roomTypeField.getText();
            String startDate = startDateField.getText();
            String endDate = endDateField.getText();

            if (roomNumberText.isEmpty() || roomType.isEmpty()
                    || startDate.isEmpty() || endDate.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Please fill in all reservation fields.");
                return;
            }

            int roomNumber;

            try {
                roomNumber = Integer.parseInt(roomNumberText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Room number must be a number.");
                return;
            }

            currentRoom = new Room(roomNumber);

            currentReservation = employee.createReservation(
                    currentCustomer,
                    currentAnimal,
                    currentRoom,
                    startDate,
                    endDate
            );


            outputArea.setText("Reservation created successfully.\n\n");
            outputArea.append(currentReservation.getReservationDetails());
        }
    }

    private class ProcessPaymentListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (currentReservation == null) {
                JOptionPane.showMessageDialog(null,
                        "Please create a reservation first.");
                return;
            }

            String amountText = amountField.getText();

            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "Please enter the payment amount.");
                return;
            }

            double amount;

            try {
                amount = Double.parseDouble(amountText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Amount must be a valid number.");
                return;
            }

            String method = paymentMethodBox.getSelectedItem().toString();

            currentPayment = new Payment(
                    currentReservation,
                    amount,
                    method
            );

            paymentIdCounter++;

            employee.processPayment(currentPayment);

            outputArea.setText("Payment processed successfully.\n\n");
            outputArea.append(currentReservation.getReservationDetails());
            outputArea.append("\n\n");
            outputArea.append(currentPayment.getPaymentDetails());
            outputArea.append("\n\n");
            outputArea.append(employee.getEmployeeInfo());
        }
    }

    private class ClearListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            customerNameField.setText("");
            phoneField.setText("");
            emailField.setText("");

            animalNameField.setText("");
            speciesField.setText("");
            breedField.setText("");
            ageField.setText("");

            roomNumberField.setText("");
            roomTypeField.setText("");
            startDateField.setText("");
            endDateField.setText("");

            amountField.setText("");
            paymentMethodBox.setSelectedIndex(0);

            outputArea.setText("");
        }
    }

    private class ExitListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.exit(0);
        }
    }











}