package com.astronaut.scheduler;

/**
 * Priority levels for tasks.
 */
public enum PriorityLevel {
    LOW, MEDIUM, HIGH;

    public static PriorityLevel fromString(String s) {
        if (s == null) throw new IllegalArgumentException("Priority cannot be null");
        switch (s.trim().toUpperCase()) {
            case "LOW": return LOW;
            case "MEDIUM": return MEDIUM;
            case "HIGH": return HIGH;
            default: throw new IllegalArgumentException("Unknown priority: " + s);
        }
    }
}
