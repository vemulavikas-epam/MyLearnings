// Collections Framework: HashSet stores unique elements and automatically prevents duplicate values.
// Set.add() Behavior: Returns true if the element was successfully added, and false if it already exists in the set.
// Data Uniqueness: Ideal for scenarios like exam registries where duplicate course names are not allowed.
// Save as com/epam/campus/UniversityExamApp.java and run from project root.

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;
public class UniqueExams {
    public static void main(String[] args) {
        try(Scanner scanner = new Scanner(System.in)){
            ExamRegistry registry = new ExamRegistry();
            System.out.println("Enter the number of Exams");
            int count = scanner.nextInt();

            if (count < 1) {
                throw new IllegalArgumentException("Please enter positive number");
            }

            scanner.nextLine();

            System.out.println("Enter Exam course names");

            for (int i = 0; i < count; i++) {
                String name = scanner.nextLine().trim();

                if (name.isEmpty()) {
                    throw new IllegalArgumentException("Exam course name cannot be blank");
                }

                if(!registry.addExam(name)){
                    System.out.println("The exam "+name+" is a duplicate");
                }
            }

            registry.displayExams();
        }
        catch (InputMismatchException e) {
            System.out.println("Please Enter Valid input in number");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}



class ExamRegistry {
    private final Set<String> exams = new HashSet<>();

    public boolean addExam(String exam){
        return exams.add(exam);
    }

    public void displayExams(){
        if(exams.isEmpty()){
            System.out.println("The List of exams is empty");
        }
        else {
            System.out.println(exams);
        }
    }
}