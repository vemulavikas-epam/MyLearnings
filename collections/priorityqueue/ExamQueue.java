// PriorityQueue & Comparator: PriorityQueue automatically sorts elements based on custom rules, here using Comparator.comparingInt to order customers by priority value.
// Custom Objects in Queues: Storing custom objects like Customer requires defining how they are compared so the PriorityQueue knows which element has the highest priority.
// Queue Operations: add() inserts elements into the queue, poll() retrieves and removes the highest-priority element, and peek() views the next element without removing it.
// Save as com/epam/campus/UniversityExamQueueApp.java and run from project root.

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExamQueue {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            ExamSupportApp examSupport = new ExamSupportApp();

            System.out.println("Enter the number of Exam Queries");
            int count = scanner.nextInt();

            if (count < 1) {
                throw new IllegalArgumentException("Please enter positive number");
            }

            scanner.nextLine();

            System.out.println("Enter exam student names with priority");

            for (int i = 0; i < count; i++) {
                System.out.println("Enter student name ");
                String name = scanner.nextLine().trim();
                System.out.println("Enter priority");
                int p = scanner.nextInt();
                examSupport.addExamQuery(name, p);
                scanner.nextLine();
            }
            examSupport.resolveQueries();

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (InputMismatchException e){
            System.out.println("Enter valid input");
        }
    }
}


class ExamQuery {
    private String studentName;
    private int priority;

    public ExamQuery(String studentName, int priority) {
        if (studentName.isEmpty()) {
            throw new IllegalArgumentException("student name cannot be blank");
        }
        this.studentName = studentName;
        this.priority = priority;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getPriority() {
        return priority;
    }
}

class ExamSupportApp {
    private final Queue<ExamQuery> order = new PriorityQueue<>(Comparator.comparingInt(ExamQuery::getPriority));

    public void addExamQuery(String name, int p) {
        order.add(new ExamQuery(name, p));
    }

    public void resolveQueries(){
        while (!order.isEmpty()){
            ExamQuery query = order.poll();
            System.out.println("Exam query for " + query.getStudentName() + " is resolved.");
            if(!order.isEmpty()){
                System.out.println("Next query to be resolved is for student " + getNextQuery());
            } else {
                System.out.println("There are no exam queries left out.");
            }
        }
    }

    public String getNextQuery(){
        if(!order.isEmpty()) {
            return order.peek().getStudentName();
        }
        return "No left over queries";
    }
}