package behavioral;

import java.util.Scanner;

import behavioral.common.LoggerUtil;
import behavioral.observer.ObserverDemo;
import behavioral.strategy.StrategyDemo;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                try {
                    LoggerUtil.info("Select Demo: 1. Observer  2. Strategy  0. Exit");
                    String choice = sc.nextLine().trim();

                    switch (choice) {
                        case "1" -> ObserverDemo.run();
                        case "2" -> StrategyDemo.run();
                        case "0" -> {
                            LoggerUtil.info("Exiting program...");
                            running = false;
                        }
                        default -> LoggerUtil.warn("Invalid choice, try again.");
                    }
                } catch (Exception e) {
                    LoggerUtil.error("Unexpected input error", e);
                }
            }
        } catch (Exception e) {
            LoggerUtil.error("Critical error in application", e);
        }
    }
}
