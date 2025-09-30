package com.astronaut.scheduler;

import java.time.LocalTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Represents a scheduled task.
 */
public class Task implements Comparable<Task> {
    private final UUID id;
    private String title;
    private LocalTime startTime;
    private LocalTime endTime;
    private PriorityLevel priority;
    private boolean completed;

    public Task(String title, LocalTime startTime, LocalTime endTime, PriorityLevel priority) {
        this.id = UUID.randomUUID();
        setTitle(title);
        setStartTime(startTime);
        setEndTime(endTime);
        setPriority(priority);
        this.completed = false;
    }

    public UUID getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Title cannot be empty");
        this.title = title.trim();
    }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) {
        if (startTime == null) throw new IllegalArgumentException("Start time cannot be null");
        this.startTime = startTime;
    }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) {
        if (endTime == null) throw new IllegalArgumentException("End time cannot be null");
        this.endTime = endTime;
    }

    public PriorityLevel getPriority() { return priority; }
    public void setPriority(PriorityLevel priority) {
        if (priority == null) throw new IllegalArgumentException("Priority cannot be null");
        this.priority = priority;
    }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    @Override
    public int compareTo(Task other) {
        int cmp = this.startTime.compareTo(other.startTime);
        if (cmp != 0) return cmp;
        cmp = this.endTime.compareTo(other.endTime);
        if (cmp != 0) return cmp;
        return this.title.compareTo(other.title);
    }

    @Override
    public String toString() {
        String done = completed ? "✓ " : "";
        return String.format("%s%s - %s: %s [%s]", done, startTime, endTime, title, priority);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task)) return false;
        Task task = (Task) o;
        return id.equals(task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
