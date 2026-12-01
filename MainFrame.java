package vehiclerental;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    private final RentalManager manager = new RentalManager();
    private final JTextArea outputArea = new JTextArea();

    public MainFrame() {
        super("Vehicle Rental Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1050, 680));
        setLocationRelativeTo(null);
        buildInterface();
        showWelcome();
    }
    private void buildInterface() {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        root.setBackground(new Color(245, 247, 250));
        setContentPane(root);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Vehicle Rental Management");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(new Color(25, 45, 75));
        JLabel subtitle = new JLabel("Fleet • Customers • Rentals • Payments • Reports");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(95, 105, 120));
        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 3));
        heading.setOpaque(false); heading.add(title); heading.add(subtitle);
        header.add(heading, BorderLayout.WEST);
        root.add(header, BorderLayout.NORTH);

        JPanel actions = new JPanel(new GridLayout(0, 4, 9, 9));
        actions.setOpaque(false);
        addAction(actions, "Add Car", this::addCar);
        addAction(actions, "Add Motorcycle", this::addMotorcycle);
        addAction(actions, "Add Van", this::addVan);
        addAction(actions, "Add Customer", this::addCustomer);
        addAction(actions, "Search Vehicle", this::searchVehicle);
        addAction(actions, "Search Customer", this::searchCustomer);
        addAction(actions, "Customer Rentals", this::showCustomerRentals);
        addAction(actions, "Rent Vehicle", this::rentVehicle);
        addAction(actions, "Return Vehicle", this::returnVehicle);
        addAction(actions, "View Vehicles", () -> displayVehicles(false));
        addAction(actions, "Available Vehicles", () -> displayVehicles(true));
        addAction(actions, "Rental History", this::displayRentals);
        addAction(actions, "Revenue Report", this::showReport);
        addAction(actions, "Save Data", this::saveData);
        addAction(actions, "Load Data", this::loadData);
        JPanel actionWrap = new JPanel(new BorderLayout());
        actionWrap.setOpaque(false);
        JLabel actionLabel = new JLabel("QUICK ACTIONS");
        actionLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        actionLabel.setForeground(new Color(100, 110, 125));
        actionLabel.setBorder(new EmptyBorder(0, 2, 8, 0));
        actionWrap.add(actionLabel, BorderLayout.NORTH);
        actionWrap.add(actions, BorderLayout.CENTER);

        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        outputArea.setForeground(new Color(35, 45, 60));
        outputArea.setBackground(Color.WHITE);
        outputArea.setMargin(new Insets(14, 14, 14, 14));
        outputArea.setLineWrap(false);
        JScrollPane scroll = new JScrollPane(outputArea);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 232)));
        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);
        center.add(actionWrap, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);
        root.add(center, BorderLayout.CENTER);

        JLabel footer = new JLabel("BIC1224 • Object-Oriented Programming Team Project");
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.setForeground(new Color(120, 130, 145));
        root.add(footer, BorderLayout.SOUTH);
    }
    private void addAction(JPanel panel, String label, Runnable action) {
        JButton button = new JButton(label);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBackground(new Color(255, 255, 255));
        button.setForeground(new Color(35, 55, 85));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 222, 232)), new EmptyBorder(10, 8, 10, 8)));
        button.addActionListener(e -> safeAction(action));
        panel.add(button);
    }
    private void safeAction(Runnable action) {
        try { action.run(); }
        catch (Exception ex) { showError(ex.getMessage() == null ? "The operation could not be completed." : ex.getMessage()); }
    }
    private void showWelcome() {
        outputArea.setText("VEHICLE RENTAL MANAGEMENT SYSTEM\n" + "=".repeat(76) +
                "\nWelcome. Choose an action above to manage vehicles, customers and rentals.\n\n" +
                "Getting started:\n  1. Add vehicles to the fleet.\n  2. Register customers.\n  3. Rent an available vehicle.\n  4. Return the vehicle and record payment.\n  5. Save your data before closing the application.\n\n" +
                "All amounts are displayed in Bangladeshi Taka (Tk).");
    }
    private String ask(String message) {
        String value = JOptionPane.showInputDialog(this, message);
        if (value == null) return null;
        if (value.isBlank()) throw new IllegalArgumentException("This field cannot be empty.");
        return value.trim();
    }
    private Integer askInt(String message) {
        String value = ask(message);
        if (value == null) return null;
        try { return Integer.parseInt(value); }
        catch (NumberFormatException ex) { throw new IllegalArgumentException("Please enter a valid whole number."); }
    }
    private Double askDouble(String message) {
        String value = ask(message);
        if (value == null) return null;
        try { return Double.parseDouble(value); }
        catch (NumberFormatException ex) { throw new IllegalArgumentException("Please enter a valid number."); }
    }
    private boolean cancelled(Object... values) {
        for (Object value : values) if (value == null) return true;
        return false;
    }
    private void addCar() {
        String reg = ask("Registration number:"); if (reg == null) return;
        String brand = ask("Brand:"); if (brand == null) return;
        String model = ask("Model:"); if (model == null) return;
        Double rate = askDouble("Daily rental rate (Tk):"); if (rate == null) return;
        Integer seats = askInt("Number of seats:"); if (seats == null) return;
        manager.addVehicle(new Car(reg, brand, model, rate, seats));
        showInfo("Car added successfully."); displayVehicles(false);
    }
    private void addMotorcycle() {
        String reg = ask("Registration number:"); if (reg == null) return;
        String brand = ask("Brand:"); if (brand == null) return;
        String model = ask("Model:"); if (model == null) return;
        Double rate = askDouble("Daily rental rate (Tk):"); if (rate == null) return;
        Integer cc = askInt("Engine capacity (cc):"); if (cc == null) return;
        manager.addVehicle(new Motorcycle(reg, brand, model, rate, cc));
        showInfo("Motorcycle added successfully."); displayVehicles(false);
    }
    private void addVan() {
        String reg = ask("Registration number:"); if (reg == null) return;
        String brand = ask("Brand:"); if (brand == null) return;
        String model = ask("Model:"); if (model == null) return;
        Double rate = askDouble("Daily rental rate (Tk):"); if (rate == null) return;
        Double capacity = askDouble("Load capacity (kg):"); if (capacity == null) return;
        manager.addVehicle(new Van(reg, brand, model, rate, capacity));
        showInfo("Van added successfully."); displayVehicles(false);
    }
    private void addCustomer() {
        String id = ask("Customer ID:"); if (id == null) return;
        String name = ask("Customer name:"); if (name == null) return;
        String phone = ask("Phone number:"); if (phone == null) return;
        manager.addCustomer(new Customer(id, name, phone));
        showInfo("Customer registered successfully."); displayCustomers();
    }
    private void searchVehicle() {
        String reg = ask("Enter vehicle registration number:"); if (reg == null) return;
        Vehicle v = manager.findVehicle(reg);
        if (v == null) showInfo("Vehicle not found."); else setOutput("VEHICLE SEARCH RESULT", v.displayDetails());
    }
    private void searchCustomer() {
        String id = ask("Enter customer ID:"); if (id == null) return;
        Customer c = manager.findCustomer(id);
        if (c == null) showInfo("Customer not found."); else setOutput("CUSTOMER SEARCH RESULT", c.displayDetails());
    }
    private void showCustomerRentals() {
        String id = ask("Enter customer ID:"); if (id == null) return;
        if (manager.findCustomer(id) == null) { showInfo("Customer not found."); return; }
        setOutput("RENTALS FOR CUSTOMER " + id, formatRentals(manager.getCustomerRentals(id)));
    }
    private void rentVehicle() {
        String customerId = ask("Customer ID:"); if (customerId == null) return;
        String reg = ask("Vehicle registration number:"); if (reg == null) return;
        Integer days = askInt("Number of rental days:"); if (days == null) return;
        try {
            Rental rental = manager.rentVehicle(customerId, reg, days);
            showInfo("Rental created successfully.\nRental ID: " + rental.getRentalId() + "\nRental cost: Tk " + String.format("%,.2f", rental.getRentalCost()));
            displayRentals();
        } catch (InvalidRentalPeriodException | VehicleUnavailableException ex) {
            showError(ex.getMessage());
        }
    }
    private void returnVehicle() {
        String id = ask("Rental ID (e.g. R1):"); if (id == null) return;
        Rental rental = manager.findRental(id);
        if (rental == null) { showInfo("Rental not found."); return; }
        if (rental.isReturned()) { showInfo("This rental has already been returned."); return; }
        Integer actualDays = askInt("How many days was the vehicle actually used?"); if (actualDays == null) return;
        String[] methods = {"Cash", "Card", "Mobile Banking"};
        String method = (String) JOptionPane.showInputDialog(this, "Select payment method:", "Payment", JOptionPane.QUESTION_MESSAGE, null, methods, methods[0]);
        if (method == null) return;
        try {
            Rental completed = manager.returnVehicle(id, actualDays, method);
            showInfo(String.format("Vehicle returned successfully.\nRental cost: Tk %,.2f\nLate fee: Tk %,.2f\nTotal payment: Tk %,.2f\nPayment method: %s", completed.getRentalCost(), completed.getLateFee(), completed.getPayment().getAmount(), method));
            displayRentals();
        } catch (InvalidRentalPeriodException ex) {
            showError(ex.getMessage());
        }
    }
    private void displayVehicles(boolean availableOnly) {
        ArrayList<Vehicle> list = availableOnly ? manager.getAvailableVehicles() : manager.getVehicles();
        StringBuilder body = new StringBuilder(String.format("%-10s | %-11s | %-12s | %-12s | %12s | %s\n", "Reg. No.", "Type", "Brand", "Model", "Daily Rate", "Status"));
        body.append("-".repeat(86)).append('\n');
        if (list.isEmpty()) body.append("No vehicles found.");
        else for (Vehicle v : list) body.append(v.displayDetails()).append('\n');
        setOutput(availableOnly ? "AVAILABLE VEHICLES" : "VEHICLE FLEET", body.toString());
    }
    private void displayCustomers() {
        StringBuilder body = new StringBuilder("CUSTOMER ID | NAME                     | PHONE\n").append("-".repeat(55)).append('\n');
        for (Customer c : manager.getCustomers()) body.append(c.displayDetails()).append('\n');
        setOutput("REGISTERED CUSTOMERS", body.toString());
    }
    private void displayRentals() { setOutput("RENTAL HISTORY", formatRentals(manager.getRentals())); }
    private String formatRentals(ArrayList<Rental> rentals) {
        StringBuilder body = new StringBuilder("RENTAL | CUSTOMER             | VEHICLE    | DAYS     | TOTAL (Tk) | STATUS\n").append("-".repeat(86)).append('\n');
        if (rentals.isEmpty()) body.append("No rental records found.\n");
        else for (Rental r : rentals) body.append(r.displayDetails()).append('\n');
        return body.toString();
    }
    private void showReport() { setOutput("REVENUE REPORT", manager.generateReport()); }
    private void saveData() {
        try { FileManager.saveAll(manager, FileManager.DEFAULT_FILE); showInfo("Data saved successfully to " + new File(FileManager.DEFAULT_FILE).getAbsolutePath()); }
        catch (IOException ex) { showError("Unable to save data: " + ex.getMessage()); }
    }
    private void loadData() {
        File file = new File(FileManager.DEFAULT_FILE);
        if (!file.exists()) { showInfo("No saved data file was found. Save data first or place " + FileManager.DEFAULT_FILE + " in the application folder."); return; }
        try { FileManager.loadAll(manager, FileManager.DEFAULT_FILE); showInfo("Data loaded successfully."); displayVehicles(false); }
        catch (IOException | ClassNotFoundException ex) { showError("Unable to load data: " + ex.getMessage()); }
    }
    private void setOutput(String heading, String body) {
        outputArea.setText(heading + "\n" + "=".repeat(Math.min(heading.length(), 76)) + "\n\n" + body);
        outputArea.setCaretPosition(0);
    }
    private void showInfo(String message) { JOptionPane.showMessageDialog(this, message, "Vehicle Rental Management", JOptionPane.INFORMATION_MESSAGE); }
    private void showError(String message) { JOptionPane.showMessageDialog(this, message, "Operation Error", JOptionPane.WARNING_MESSAGE); }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) { }
            new MainFrame().setVisible(true);
        });
    }
}
