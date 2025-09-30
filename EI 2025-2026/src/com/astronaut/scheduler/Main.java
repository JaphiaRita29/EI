package com.astronaut.scheduler;

import com.astronaut.scheduler.exceptions.TaskConflictException;
import com.astronaut.scheduler.exceptions.TaskNotFoundException;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

/**
 * Console UI for the Astronaut Daily Schedule Organizer.
 * Follows "no while(true) with hard-coded flags" guidance by using a controlled loop.
 */
public class Main {
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("HH:mm");

    public static void main(String[] args) {
        ScheduleManager manager = ScheduleManager.getInstance();
        ConsoleNotifier consoleNotifier = new ConsoleNotifier();
        manager.addObserver(consoleNotifier);

        Scanner scanner = new Scanner(System.in);
        boolean exitRequested = false;

        System.out.println("Welcome to Astronaut Daily Schedule Organizer");
        while (!exitRequested) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addTaskFlow(scanner, manager); break;
                    case "2": removeTaskFlow(scanner, manager); break;
                    case "3": editTaskFlow(scanner, manager); break;
                    case "4": markCompletedFlow(scanner, manager); break;
                    case "5": viewAllFlow(manager); break;
                    case "6": viewByPriorityFlow(scanner, manager); break;
                    case "7": exitRequested = true; System.out.println("Exiting. Goodbye!"); break;
                    default: System.out.println("Invalid option. Please choose 1-7."); break;
                }
            } catch (IllegalArgumentException | TaskConflictException | TaskNotFoundException ex) {
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Unexpected error: " + ex.getMessage());
                ex.printStackTrace();
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("--- Menu ---");
        System.out.println("1. Add Task");
        System.out.println("2. Remove Task (by title)"); // for simplicity
        System.out.println("3. Edit Task (by id)"); 
        System.out.println("4. Mark Task as Completed (by id)");
        System.out.println("5. View All Tasks");
        System.out.println("6. View Tasks by Priority");
        System.out.println("7. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addTaskFlow(Scanner scanner, ScheduleManager manager) throws TaskConflictException {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Start time (HH:mm): ");
        String start = scanner.nextLine();
        System.out.print("End time (HH:mm): ");
        String end = scanner.nextLine();
        System.out.print("Priority (Low/Medium/High): ");
        String priority = scanner.nextLine();

        Task t = TaskFactory.createTask(title, start, end, priority);
        manager.addTask(t);
    }

    private static void removeTaskFlow(Scanner scanner, ScheduleManager manager) throws TaskNotFoundException {
        System.out.print("Title of task to remove: ");
        String title = scanner.nextLine();
        manager.removeTaskByTitle(title);
    }

    private static void editTaskFlow(Scanner scanner, ScheduleManager manager) throws TaskNotFoundException, TaskConflictException {
        System.out.print("Enter task id to edit: ");
        String idStr = scanner.nextLine();
        UUID id = UUID.fromString(idStr.trim());
        System.out.print("New Title (leave blank to keep): ");
        String newTitle = scanner.nextLine();
        System.out.print("New Start (HH:mm) (leave blank to keep): ");
        String newStart = scanner.nextLine();
        System.out.print("New End (HH:mm) (leave blank to keep): ");
        String newEnd = scanner.nextLine();
        System.out.print("New Priority (Low/Medium/High) (leave blank to keep): ");
        String newPriority = scanner.nextLine();

        LocalTime s = null, e = null;
        if (!newStart.trim().isEmpty()) s = LocalTime.parse(newStart.trim(), F);
        if (!newEnd.trim().isEmpty()) e = LocalTime.parse(newEnd.trim(), F);
        PriorityLevel p = null;
        if (!newPriority.trim().isEmpty()) p = PriorityLevel.fromString(newPriority);

        manager.editTask(id, newTitle.trim().isEmpty() ? null : newTitle, s, e, p);
    }

    private static void markCompletedFlow(Scanner scanner, ScheduleManager manager) throws TaskNotFoundException {
        System.out.print("Enter task id to mark completed: ");
        String idStr = scanner.nextLine();
        UUID id = UUID.fromString(idStr.trim());
        manager.markTaskCompleted(id);
    }

    private static void viewAllFlow(ScheduleManager manager) {
        List<Task> tasks = manager.getAllTasksSorted();
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
            return;
        }
        for (Task t : tasks) {
            System.out.println(t.toString() + " (id=" + t.getId() + ")");
        }
    }

    private static void viewByPriorityFlow(Scanner scanner, ScheduleManager manager) {
        System.out.print("Priority to view (Low/Medium/High): ");
        String pr = scanner.nextLine();
        PriorityLevel p = PriorityLevel.fromString(pr);
        List<Task> tasks = manager.getTasksByPriority(p);
        if (tasks.isEmpty()) {
            System.out.println("No tasks for priority: " + p);
            return;
        }
        for (Task t : tasks) {
            System.out.println(t.toString() + " (id=" + t.getId() + ")");
        }
    }
}
