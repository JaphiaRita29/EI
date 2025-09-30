package com.astronaut.scheduler;

/**
 * Observer interface for schedule events.
 */
public interface ScheduleObserver {
    void update(String message);
}
