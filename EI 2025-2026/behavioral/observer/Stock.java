package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

import behavioral.common.LoggerUtil;
import behavioral.common.ValidationUtil;

public class Stock {
    private final List<StockObserver> observers = new ArrayList<>();
    private double price;

    public void registerObserver(StockObserver observer) {
        if (observer == null) {
            LoggerUtil.warn("Attempted to register a null observer - ignored.");
            return;
        }
        observers.add(observer);
        LoggerUtil.info("Observer registered: " + observer.getName());
    }

    public void removeObserver(StockObserver observer) {
        if (observer == null || !observers.remove(observer)) {
            LoggerUtil.warn("Attempted to remove observer that was not registered.");
        } else {
            LoggerUtil.info("Observer removed: " + observer.getName());
        }
    }

    public void setPrice(double price) {
        try {
            ValidationUtil.validatePrice(price);
            this.price = price;
            LoggerUtil.info("Stock price updated to $" + price);
            notifyObservers();
        } catch (IllegalArgumentException e) {
            LoggerUtil.error("Invalid price input", e);
        }
    }

    private void notifyObservers() {
        if (observers.isEmpty()) {
            LoggerUtil.warn("No observers registered. Skipping notifications.");
            return;
        }
        for (StockObserver observer : observers) {
            try {
                observer.update(price);
            } catch (Exception e) {
                LoggerUtil.error("Failed to notify observer: " + observer.getName(), e);
            }
        }
    }
}
