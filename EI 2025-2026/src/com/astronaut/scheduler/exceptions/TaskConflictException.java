package com.astronaut.scheduler.exceptions;

/**
 * Thrown when a task conflicts with existing scheduled tasks.
 */
public class TaskConflictException extends Exception {
    public TaskConflictException(String message) {
        super(message);
    }
}
