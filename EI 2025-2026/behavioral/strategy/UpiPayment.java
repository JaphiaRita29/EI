package behavioral.strategy;

import behavioral.common.LoggerUtil;

public class UpiPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        LoggerUtil.info("Paid $" + amount + " using UPI.");
    }
}
