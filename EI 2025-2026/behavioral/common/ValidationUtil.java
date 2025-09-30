package behavioral.common;

public class ValidationUtil {

    public static void validatePrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Stock price must be greater than zero");
        }
    }

    public static void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
    }
}
