package vehiclerental;

import java.io.Serializable;

public class Customer implements Serializable, Displayable {
    private static final long serialVersionUID = 1L;
    private final String customerId;
    private final String name;
    private final String phone;
    public Customer(String customerId, String name, String phone) {
        this.customerId = required(customerId, "Customer ID");
        this.name = required(name, "Customer name");
        this.phone = required(phone, "Phone number");
        if (!this.phone.matches("[0-9+()\\- ]{7,20}")) throw new IllegalArgumentException("Enter a valid phone number.");
    }
    private static String required(String s, String field) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException(field + " cannot be empty.");
        return s.trim();
    }
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    @Override public String displayDetails() { return String.format("%-10s | %-24s | %s", customerId, name, phone); }
    @Override public String toString() { return displayDetails(); }
}
