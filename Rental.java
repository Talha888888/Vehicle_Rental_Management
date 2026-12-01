package vehiclerental;

import java.io.Serializable;
import java.time.LocalDate;

public class Rental implements Serializable, Displayable {
    private static final long serialVersionUID = 1L;
    private final String rentalId;
    private final Customer customer;
    private final Vehicle vehicle;
    private final int agreedDays;
    private final double rentalCost;
    private final LocalDate rentalDate;
    private boolean returned;
    private int actualDays;
    private double lateFee;
    private Payment payment;
    public Rental(String rentalId, Customer customer, Vehicle vehicle, int agreedDays) {
        this.rentalId = rentalId; this.customer = customer; this.vehicle = vehicle; this.agreedDays = agreedDays;
        this.rentalCost = vehicle.calculateRentalCost(agreedDays); this.rentalDate = LocalDate.now();
    }
    public void completeReturn(int actualDays, String paymentMethod) throws InvalidRentalPeriodException {
        if (returned) throw new IllegalStateException("This rental has already been returned.");
        if (actualDays <= 0) throw new InvalidRentalPeriodException("Days used must be a positive whole number.");
        this.actualDays = actualDays;
        this.lateFee = vehicle.calculateLateFee(Math.max(0, actualDays - agreedDays));
        this.payment = new Payment(rentalCost + lateFee, paymentMethod);
        this.returned = true;
        vehicle.setAvailable(true);
    }
    public String getRentalId() { return rentalId; }
    public Customer getCustomer() { return customer; }
    public Vehicle getVehicle() { return vehicle; }
    public int getAgreedDays() { return agreedDays; }
    public double getRentalCost() { return rentalCost; }
    public LocalDate getRentalDate() { return rentalDate; }
    public boolean isReturned() { return returned; }
    public int getActualDays() { return actualDays; }
    public double getLateFee() { return lateFee; }
    public Payment getPayment() { return payment; }
    @Override public String displayDetails() {
        return String.format("%-6s | %-20s | %-10s | %2d days | Tk %,10.2f | %s", rentalId, customer.getName(), vehicle.getRegistrationNumber(), agreedDays, rentalCost + lateFee, returned ? "Returned" : "Active");
    }
    @Override public String toString() { return displayDetails(); }
}
