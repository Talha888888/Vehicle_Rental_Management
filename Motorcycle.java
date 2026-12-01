package vehiclerental;

public class Motorcycle extends Vehicle {
    private static final long serialVersionUID = 1L;
    private final int engineCapacityCc;
    public Motorcycle(String registrationNumber, String brand, String model, double dailyRate, int engineCapacityCc) {
        super(registrationNumber, brand, model, dailyRate);
        if (engineCapacityCc <= 0) throw new IllegalArgumentException("Engine capacity must be positive.");
        this.engineCapacityCc = engineCapacityCc;
    }
    public int getEngineCapacityCc() { return engineCapacityCc; }
    @Override public double calculateRentalCost(int days) {
        double amount = getDailyRate() * days;
        return days > 5 ? amount * 0.95 : amount;
    }
    @Override public String getType() { return "Motorcycle"; }
}
