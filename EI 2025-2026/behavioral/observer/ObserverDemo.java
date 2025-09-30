package behavioral.observer;

import behavioral.common.LoggerUtil;

public class ObserverDemo {
    public static void run() {
        try {
            Stock stock = new Stock();

            Investor alice = new Investor("Alice");
            Investor bob = new Investor("Bob");

            stock.registerObserver(alice);
            stock.registerObserver(bob);

            stock.setPrice(100);
            stock.setPrice(105);

            stock.removeObserver(bob);
            stock.setPrice(110);

            stock.setPrice(-10); // Should be handled gracefully

            stock.removeObserver(bob); // Trying to remove again, logs warning
        } catch (Exception e) {
            LoggerUtil.error("Unexpected error in ObserverDemo", e);
        }
    }
}
