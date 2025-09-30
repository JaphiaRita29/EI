package com.astronaut.scheduler;

import com.astronaut.scheduler.exceptions.TaskConflictException;
import com.astronaut.scheduler.exceptions.TaskNotFoundException;
import com.astronaut.scheduler.utils.LoggerFactory;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

/**
 * Singleton manager which stores tasks and notifies observers on changes/conflicts.
 */
public class ScheduleManager {
    private static volatile ScheduleManager instance;
    private final List<Task> tasks;
    private final List<ScheduleObserver> observers;
    private final Logger logger;

    private ScheduleManager() {
        this.tasks = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.logger = LoggerFactory.getLogger();
    }

    public static ScheduleManager getInstance() {
        if (instance == null) {
            synchronized (ScheduleManager.class) {
                if (instance == null) {
                    instance = new ScheduleManager();
                }
            }
        }
        return instance;
    }

    public synchronized void addObserver(ScheduleObserver observer) {
        if (observer != null && !observers.contains(observer)) observers.add(observer);
    }

    public synchronized void removeObserver(ScheduleObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String message) {
        for (ScheduleObserver o : observers) {
            try { o.update(message); } catch (Exception ex) { logger.warning("Observer failed: " + ex.getMessage()); }
        }
    }

    public synchronized void addTask(Task task) throws TaskConflictException {
        if (task == null) throw new IllegalArgumentException("Task cannot be null");
        // Check overlaps
        for (Task t : tasks) {
            if (isOverlapping(t.getStartTime(), t.getEndTime(), task.getStartTime(), task.getEndTime())) {
                String msg = String.format("Task conflicts with existing task \"%s\".", t.getTitle());
                notifyObservers(msg);
                logger.warning(msg);
                throw new TaskConflictException(msg);
            }
        }
        tasks.add(task);
        logger.info("Task added: " + task.getTitle());
        notifyObservers("Task added successfully: " + task.getTitle());
    }

    public synchronized void removeTaskByTitle(String title) throws TaskNotFoundException {
        Task found = null;
        for (Task t : tasks) {
            if (t.getTitle().equalsIgnoreCase(title)) {
                found = t; break;
            }
        }
        if (found == null) {
            String msg = "Task not found: " + title;
            logger.warning(msg);
            throw new TaskNotFoundException(msg);
        }
        tasks.remove(found);
        logger.info("Task removed: " + found.getTitle());
        notifyObservers("Task removed successfully: " + found.getTitle());
    }

    public synchronized void removeTaskById(UUID id) throws TaskNotFoundException {
        Task found = null;
        for (Task t : tasks) {
            if (t.getId().equals(id)) { found = t; break; }
        }
        if (found == null) {
            String msg = "Task not found for id: " + id;
            logger.warning(msg);
            throw new TaskNotFoundException(msg);
        }
        tasks.remove(found);
        logger.info("Task removed: " + found.getTitle());
        notifyObservers("Task removed successfully: " + found.getTitle());
    }

    public synchronized void editTask(UUID id, String newTitle, LocalTime newStart, LocalTime newEnd, PriorityLevel newPriority) throws TaskNotFoundException, TaskConflictException {
        Task target = null;
        for (Task t : tasks) {
            if (t.getId().equals(id)) { target = t; break; }
        }
        if (target == null) {
            String msg = "Task not found for edit: " + id;
            logger.warning(msg);
            throw new TaskNotFoundException(msg);
        }
        // Validate new times
        if (newStart != null && newEnd != null && !newStart.isBefore(newEnd)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }
        // Check conflict with other tasks (excluding self)
        for (Task t : tasks) {
            if (t.getId().equals(target.getId())) continue;
            LocalTime s = newStart != null ? newStart : target.getStartTime();
            LocalTime e = newEnd != null ? newEnd : target.getEndTime();
            if (isOverlapping(t.getStartTime(), t.getEndTime(), s, e)) {
                String msg = String.format("Edited task would conflict with existing task \"%s\".", t.getTitle());
                notifyObservers(msg);
                logger.warning(msg);
                throw new TaskConflictException(msg);
            }
        }
        // Apply changes
        if (newTitle != null && !newTitle.trim().isEmpty()) target.setTitle(newTitle);
        if (newStart != null) target.setStartTime(newStart);
        if (newEnd != null) target.setEndTime(newEnd);
        if (newPriority != null) target.setPriority(newPriority);

        logger.info("Task edited: " + target.getTitle());
        notifyObservers("Task updated: " + target.getTitle());
    }

    public synchronized void markTaskCompleted(UUID id) throws TaskNotFoundException {
        Task target = null;
        for (Task t : tasks) {
            if (t.getId().equals(id)) { target = t; break; }
        }
        if (target == null) {
            String msg = "Task not found for completion: " + id;
            logger.warning(msg);
            throw new TaskNotFoundException(msg);
        }
        target.setCompleted(true);
        logger.info("Task marked completed: " + target.getTitle());
        notifyObservers("Task marked completed: " + target.getTitle());
    }

    public synchronized List<Task> getAllTasksSorted() {
        List<Task> copy = new ArrayList<>(tasks);
        Collections.sort(copy);
        return copy;
    }

    public synchronized List<Task> getTasksByPriority(PriorityLevel priority) {
        List<Task> result = new ArrayList<>();
        for (Task t : tasks) {
            if (t.getPriority() == priority) result.add(t);
        }
        Collections.sort(result);
        return result;
    }

    private boolean isOverlapping(LocalTime aStart, LocalTime aEnd, LocalTime bStart, LocalTime bEnd) {
        // Overlap exists if startA < endB AND startB < endA
        return aStart.isBefore(bEnd) && bStart.isBefore(aEnd);
    }
}
