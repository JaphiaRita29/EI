package behavioral.strategy;

import behavioral.common.LoggerUtil;
import behavioral.common.ValidationUtil;

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        try {
            ValidationUtil.validateAmount(amount);
            LoggerUtil.info("Paid $" + amount + " using Credit Card.");
        } catch (IllegalArgumentException e) {
            LoggerUtil.error("Credit card payment failed", e);
        }
    }
}
