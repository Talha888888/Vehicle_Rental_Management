package vehiclerental;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Payment implements Serializable {
    private static final long serialVersionUID = 1L;
    private final double amount;
    private final String method;
    private final LocalDateTime paymentDate;
    public Payment(double amount, String method) {
        if (!Double.isFinite(amount) || amount < 0) throw new IllegalArgumentException("Payment amount cannot be negative.");
        if (method == null || method.isBlank()) throw new IllegalArgumentException("Payment method is required.");
        this.amount = amount; this.method = method; this.paymentDate = LocalDateTime.now();
    }
    public double getAmount() { return amount; }
    public String getMethod() { return method; }
    public LocalDateTime getPaymentDate() { return paymentDate; }
    public String displayDetails() { return String.format("Tk %,.2f via %s on %s", amount, method, paymentDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"))); }
}
