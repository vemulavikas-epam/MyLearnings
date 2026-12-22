// High cohesion means a class focuses on one clear, related set of responsibilities.
// Here, StudentRecord handles only student data, and ExamEvaluator handles only grading logic.


class StudentRecord {
    private String name;
    private int marks;

    public StudentRecord(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() { return name; }
    public int getMarks() { return marks; }
}

class ExamEvaluator {
    public String calculateGrade(StudentRecord student) {
        if (student.getMarks() >= 75) {
            return "Grade A";
        }
        return "Grade B";
    }
}

public class ExamRecordHighCohesion {
    public static void main(String[] args) {
        StudentRecord student = new StudentRecord("Akash", 85);
        ExamEvaluator evaluator = new ExamEvaluator();

        System.out.println(student.getName() + " earned: " + evaluator.calculateGrade(student));
    }
}