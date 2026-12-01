package vehiclerental;

public class Car extends Vehicle {
    private static final long serialVersionUID = 1L;
    private final int numberOfSeats;
    public Car(String registrationNumber, String brand, String model, double dailyRate, int numberOfSeats) {
        super(registrationNumber, brand, model, dailyRate);
        if (numberOfSeats <= 0) throw new IllegalArgumentException("Number of seats must be positive.");
        this.numberOfSeats = numberOfSeats;
    }
    public int getNumberOfSeats() { return numberOfSeats; }
    @Override public double calculateRentalCost(int days) { return getDailyRate() * days; }
    @Override public String getType() { return "Car"; }
}
