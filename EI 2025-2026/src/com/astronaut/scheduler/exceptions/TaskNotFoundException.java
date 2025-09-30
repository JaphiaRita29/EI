package com.astronaut.scheduler.exceptions;

/**
 * Thrown when a requested task is not found.
 */
public class TaskNotFoundException extends Exception {
    public TaskNotFoundException(String message) {
        super(message);
    }
}
