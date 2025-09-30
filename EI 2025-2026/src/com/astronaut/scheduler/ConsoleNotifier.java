package com.astronaut.scheduler;

/**
 * Simple observer that prints notifications to the console.
 */
public class ConsoleNotifier implements ScheduleObserver {
    @Override
    public void update(String message) {
        System.out.println("[NOTIFICATION] " + message);
    }
}
