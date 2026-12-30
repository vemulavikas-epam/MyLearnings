// HashMap stores key-value pairs (like student name and grade) with fast O(1) lookups and insertions.
// Map.Entry represents a key-value pair, enabling efficient iteration over map entries using entrySet().
// Key uniqueness ensures that each student name maps to one grade, throwing an exception on duplicate keys.

package com.epam.campus;

import java.util.HashMap;
import java.util.Map;
import java.util.InputMismatchException;
import java.util.Scanner;

class ExamGradeManager {

    private final Map<String, String> gradeSheet = new HashMap<>();

    public void addStudent(String name, String grade) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Student name cannot be null or empty"
            );
        }

        if (grade == null || grade.isBlank()) {
            throw new IllegalArgumentException(
                    "Student grade cannot be null or empty"
            );
        }

        if (gradeSheet.containsKey(name)) {
            throw new IllegalArgumentException(
                    "Student already exists: " + name
            );
        }

        gradeSheet.put(name, grade);
    }

    public String getGrade(String name) {

        if (!gradeSheet.containsKey(name)) {
            return "Student not found";
        }

        return gradeSheet.get(name);
    }

    public boolean removeStudent(String name) {

        return gradeSheet.remove(name) != null;
    }

    public void printAllGrades() {

        if (gradeSheet.isEmpty()) {
            System.out.println("No students available");
            return;
        }

        System.out.println("Student Grade List:");

        for (Map.Entry<String, String> entry : gradeSheet.entrySet()) {

            System.out.println(
                    "Name: " + entry.getKey()
                            + ", Grade: " + entry.getValue()
            );
        }
    }
}

public class UniversityExamGradeMapApp {

    public static void main(String[] args) {

        ExamGradeManager gradeMap = new ExamGradeManager();

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("Enter the number of students:");
            int n = scanner.nextInt();
            scanner.nextLine();

            if (n <= 0) {
                throw new IllegalArgumentException(
                        "Number of students must be positive"
                );
            }

            for (int i = 0; i < n; i++) {

                System.out.println("Enter student name:");
                String name = scanner.nextLine();

                System.out.println("Enter student grade:");
                String grade = scanner.nextLine();

                gradeMap.addStudent(name, grade);

                System.out.println("Student added successfully");
            }

            gradeMap.printAllGrades();

            System.out.println("Enter student name to search:");
            String searchName = scanner.nextLine();

            System.out.println(
                    "Result: " + gradeMap.getGrade(searchName)
            );

            System.out.println("Enter student name to remove:");
            String removeName = scanner.nextLine();

            if (gradeMap.removeStudent(removeName)) {
                System.out.println("Student removed successfully");
            } else {
                System.out.println("Student not found");
            }

            System.out.println("Updated Grade List:");
            gradeMap.printAllGrades();

        } catch (InputMismatchException e) {

            System.out.println(
                    "Invalid input. Please enter a valid integer."
            );

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }
}