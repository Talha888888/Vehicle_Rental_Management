package vehiclerental;

public class Van extends Vehicle {
    private static final long serialVersionUID = 1L;
    private final double loadCapacityKg;
    public Van(String registrationNumber, String brand, String model, double dailyRate, double loadCapacityKg) {
        super(registrationNumber, brand, model, dailyRate);
        if (!Double.isFinite(loadCapacityKg) || loadCapacityKg <= 0) throw new IllegalArgumentException("Load capacity must be positive.");
        this.loadCapacityKg = loadCapacityKg;
    }
    public double getLoadCapacityKg() { return loadCapacityKg; }
    @Override public double calculateRentalCost(int days) { return getDailyRate() * days * 1.10; }
    @Override public double calculateLateFee(int lateDays) { return getDailyRate() * 2.0 * Math.max(0, lateDays); }
    @Override public String getType() { return "Van"; }
}
