// LinkedList provides efficient insertion and deletion operations at both ends, making it ideal for dynamic task lists.
// ListIterator extends Iterator to allow bi-directional traversal (forward and backward) through list elements.
// Interactive CLI loops let users dynamically perform operations like add, remove, and display until exit.

package com.epam.campus;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

class ExamTaskManager {
    private final List<String> tasks = new LinkedList<>();

    public boolean addTask(String task) throws IllegalArgumentException {
        if (task == null || task.trim().isEmpty()) {
            throw new IllegalArgumentException("The exam task should not be null or blank");
        }
        return tasks.add(task);
    }

    public boolean removeTask(String task) throws IllegalArgumentException {
        if (task == null || task.trim().isEmpty()) {
            throw new IllegalArgumentException("The exam task should not be null or blank");
        } else if (tasks.isEmpty()) {
            System.out.println("Exam task list is empty");
            return false;
        }
        return tasks.remove(task);
    }

    public void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("There are no exam tasks left to do");
        } else {
            ListIterator<String> iterator = tasks.listIterator();
            System.out.println("The scheduled exam tasks are:");
            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }
        }
    }
}

public class UniversityExamTaskManagerApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ExamTaskManager tasks = new ExamTaskManager();
            while (true) {
                System.out.println("Enter the operation you want perform add/remove/display tasks or exit");
                String operation = scanner.next();
                scanner.nextLine();
                if (operation.equals("add")) {
                    System.out.println("Enter the exam task");
                    if (tasks.addTask(scanner.nextLine())) {
                        System.out.println("Added exam task");
                    }
                } else if (operation.equals("remove")) {
                    System.out.println("Enter the exam task");
                    if (tasks.removeTask(scanner.nextLine())) {
                        System.out.println("Removed exam task");
                    } else {
                        System.out.println("Failed to remove the task : its not in the task list");
                    }
                } else if (operation.equals("display")) {
                    tasks.displayTasks();
                } else if (operation.equals("exit")) {
                    System.out.println("Program ending");
                    break;
                } else {
                    System.out.println("Please enter valid operation from the list of operations");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Enter valid input as number");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}