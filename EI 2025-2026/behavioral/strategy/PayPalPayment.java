package behavioral.strategy;

import behavioral.common.LoggerUtil;

public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        LoggerUtil.info("Paid $" + amount + " using PayPal.");
    }
}
