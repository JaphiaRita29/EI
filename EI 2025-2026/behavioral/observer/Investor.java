package behavioral.observer;

import behavioral.common.LoggerUtil;

public class Investor implements StockObserver {
    private final String name;

    public Investor(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Investor name cannot be null or blank");
        }
        this.name = name;
    }

    @Override
    public void update(double price) {
        LoggerUtil.info("Investor " + name + " notified. New stock price: $" + price);
    }

    @Override
    public String getName() {
        return name;
    }
}
