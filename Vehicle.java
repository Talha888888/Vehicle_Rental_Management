package vehiclerental;

import java.io.Serializable;

public abstract class Vehicle implements Serializable, Displayable {
    private static final long serialVersionUID = 1L;
    private final String registrationNumber;
    private final String brand;
    private final String model;
    private final double dailyRate;
    private boolean available;

    protected Vehicle(String registrationNumber, String brand, String model, double dailyRate) {
        this.registrationNumber = requireText(registrationNumber, "Registration number");
        this.brand = requireText(brand, "Brand");
        this.model = requireText(model, "Model");
        if (!Double.isFinite(dailyRate) || dailyRate <= 0) throw new IllegalArgumentException("Daily rate must be a positive number.");
        this.dailyRate = dailyRate;
        this.available = true;
    }
    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " cannot be empty.");
        return value.trim();
    }
    public abstract double calculateRentalCost(int days);
    public double calculateLateFee(int lateDays) { return dailyRate * 1.5 * Math.max(0, lateDays); }
    public abstract String getType();
    public String getRegistrationNumber() { return registrationNumber; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getDailyRate() { return dailyRate; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    @Override public String displayDetails() {
        return String.format("%-10s | %-11s | %-12s | %-12s | Tk %,10.2f | %s", registrationNumber, getType(), brand, model, dailyRate, available ? "Available" : "Rented");
    }
    @Override public String toString() { return displayDetails(); }
}
