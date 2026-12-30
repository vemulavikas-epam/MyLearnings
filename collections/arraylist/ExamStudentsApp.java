// ArrayList maintains an ordered collection and allows dynamic resizing.
// Iterator provides a cursor-based way to traverse collection elements sequentially.
// Enhanced for-loop (forEach) offers a clean, readable shorthand for iterating through lists.

package com.epam.campus;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.InputMismatchException;
import java.util.Scanner;

class ExamStudents {

    private ArrayList<String> studentNames = new ArrayList<>();

    public void addStudent(String name) {
        studentNames.add(name);
    }

    public void displayStudentsUsingForEach() {

        if (studentNames.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        System.out.println("Printing student names using for each");

        for (String student : studentNames) {
            System.out.println(student);
        }
    }

    public void displayStudentsUsingIterator() {

        if (studentNames.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        System.out.println("Printing student names using iterator");

        Iterator<String> names = studentNames.iterator();

        while (names.hasNext()) {
            System.out.println(names.next());
        }
    }
}

public class ExamStudentsApp {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            ExamStudents examStudents = new ExamStudents();

            System.out.println("Enter the number of Students");
            int count = scanner.nextInt();

            if (count < 1) {
                throw new IllegalArgumentException("Please enter positive number");
            }

            scanner.nextLine();

            System.out.println("Enter student names");

            for (int i = 0; i < count; i++) {
                String name = scanner.nextLine().trim();

                if (name.isEmpty()) {
                    throw new IllegalArgumentException("Student name cannot be blank");
                }

                examStudents.addStudent(name);
            }

            examStudents.displayStudentsUsingForEach();
            examStudents.displayStudentsUsingIterator();

        } catch (InputMismatchException e) {
            System.out.println("Please Enter Valid input in number");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}