package com.astronaut.scheduler;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Factory to create Task objects. Validates input formats.
 */
public class TaskFactory {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    public static Task createTask(String title, String start, String end, String priorityStr) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        LocalTime startTime = parseTime(start);
        LocalTime endTime = parseTime(end);
        if (!startTime.isBefore(endTime)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }
        PriorityLevel priority = PriorityLevel.fromString(priorityStr);
        return new Task(title, startTime, endTime, priority);
    }

    private static LocalTime parseTime(String timeStr) {
        if (timeStr == null) throw new IllegalArgumentException("Time cannot be null");
        try {
            return LocalTime.parse(timeStr.trim(), FORMATTER);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Invalid time format. Use HH:mm (00:00 - 23:59). Input: " + timeStr);
        }
    }
}
