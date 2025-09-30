package behavioral.observer;

public interface StockObserver {
    void update(double price);

    String getName();
}
