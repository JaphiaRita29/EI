package behavioral.strategy;

import behavioral.common.LoggerUtil;

public class StrategyDemo {
    public static void run() {
        try {
            PaymentStrategy paymentMethod = new CreditCardPayment();
            paymentMethod.pay(250);

            paymentMethod = new PayPalPayment();
            paymentMethod.pay(500);

            paymentMethod = new UpiPayment();
            paymentMethod.pay(-50); // Will be caught and logged gracefully
        } catch (Exception e) {
            LoggerUtil.error("Unexpected error in StrategyDemo", e);
        }
    }
}
