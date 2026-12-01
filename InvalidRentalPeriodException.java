package vehiclerental;

public class InvalidRentalPeriodException extends Exception {
    private static final long serialVersionUID = 1L;
    public InvalidRentalPeriodException(String message) { super(message); }
}
