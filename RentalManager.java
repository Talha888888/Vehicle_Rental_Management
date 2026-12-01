package vehiclerental;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public class RentalManager implements Serializable, Reportable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private HashMap<String, Customer> customers = new HashMap<>();
    private ArrayList<Rental> rentals = new ArrayList<>();
    private int rentalCounter = 1;

    public void addVehicle(Vehicle vehicle) {
        if (vehicle == null) throw new IllegalArgumentException("Vehicle is required.");
        if (findVehicle(vehicle.getRegistrationNumber()) != null) throw new IllegalArgumentException("A vehicle with this registration number already exists.");
        vehicles.add(vehicle);
    }
    public void addCustomer(Customer customer) {
        if (customer == null) throw new IllegalArgumentException("Customer is required.");
        if (customers.containsKey(key(customer.getCustomerId()))) throw new IllegalArgumentException("This customer ID is already registered.");
        customers.put(key(customer.getCustomerId()), customer);
    }
    public Vehicle findVehicle(String registrationNumber) {
        if (registrationNumber == null) return null;
        for (Vehicle v : vehicles) if (v.getRegistrationNumber().equalsIgnoreCase(registrationNumber.trim())) return v;
        return null;
    }
    public Customer findCustomer(String customerId) { return customerId == null ? null : customers.get(key(customerId)); }
    private String key(String value) { return value.trim().toUpperCase(Locale.ROOT); }
    public Rental rentVehicle(String customerId, String registrationNumber, int days)
            throws InvalidRentalPeriodException, VehicleUnavailableException {
        if (days <= 0) throw new InvalidRentalPeriodException("Rental period must be a positive whole number.");
        Customer customer = findCustomer(customerId);
        if (customer == null) throw new IllegalArgumentException("Customer not found: " + customerId);
        Vehicle vehicle = findVehicle(registrationNumber);
        if (vehicle == null) throw new IllegalArgumentException("Vehicle not found: " + registrationNumber);
        if (!vehicle.isAvailable()) throw new VehicleUnavailableException("This vehicle is already rented and is not available.");
        Rental rental = new Rental("R" + rentalCounter++, customer, vehicle, days);
        rentals.add(rental);
        vehicle.setAvailable(false);
        return rental;
    }
    public Rental findRental(String rentalId) {
        if (rentalId == null) return null;
        for (Rental r : rentals) if (r.getRentalId().equalsIgnoreCase(rentalId.trim())) return r;
        return null;
    }
    public Rental returnVehicle(String rentalId, int actualDays, String paymentMethod) throws InvalidRentalPeriodException {
        Rental rental = findRental(rentalId);
        if (rental == null) throw new IllegalArgumentException("Rental not found: " + rentalId);
        rental.completeReturn(actualDays, paymentMethod);
        return rental;
    }
    public ArrayList<Vehicle> getVehicles() { return new ArrayList<>(vehicles); }
    public ArrayList<Vehicle> getAvailableVehicles() {
        ArrayList<Vehicle> result = new ArrayList<>();
        for (Vehicle v : vehicles) if (v.isAvailable()) result.add(v);
        return result;
    }
    public ArrayList<Customer> getCustomers() { return new ArrayList<>(customers.values()); }
    public ArrayList<Rental> getRentals() { return new ArrayList<>(rentals); }
    public ArrayList<Rental> getCustomerRentals(String customerId) {
        ArrayList<Rental> result = new ArrayList<>();
        for (Rental r : rentals) if (r.getCustomer().getCustomerId().equalsIgnoreCase(customerId.trim())) result.add(r);
        return result;
    }
    // Package-private accessors are used only by FileManager to preserve object references during serialization.
    ArrayList<Vehicle> vehiclesForStorage() { return vehicles; }
    HashMap<String, Customer> customersForStorage() { return customers; }
    ArrayList<Rental> rentalsForStorage() { return rentals; }
    int getRentalCounter() { return rentalCounter; }
    void restoreData(ArrayList<Vehicle> vehicles, HashMap<String, Customer> customers, ArrayList<Rental> rentals, int counter) {
        this.vehicles = vehicles; this.customers = customers; this.rentals = rentals; this.rentalCounter = counter;
    }
    @Override public String generateReport() {
        double car = 0, motorcycle = 0, van = 0, total = 0;
        for (Rental r : rentals) {
            if (!r.isReturned() || r.getPayment() == null) continue;
            double paid = r.getPayment().getAmount();
            switch (r.getVehicle().getType()) {
                case "Car" -> car += paid;
                case "Motorcycle" -> motorcycle += paid;
                case "Van" -> van += paid;
                default -> { }
            }
            total += paid;
        }
        return String.format(Locale.US,
                "REVENUE REPORT\n========================================\nCar:          Tk %,.2f\nMotorcycle:   Tk %,.2f\nVan:          Tk %,.2f\n----------------------------------------\nGrand Total:  Tk %,.2f\n\nOnly completed and paid rentals are included.", car, motorcycle, van, total);
    }
}
