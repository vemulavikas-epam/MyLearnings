// A custom immutable class represents data that cannot be modified after creation.
// All fields are private and final, there are no setters, and the class is final.
// Save as ImmutableExamResult.java and run: java ImmutableExamResult.java (Java 11+)

import java.util.List;
import java.util.ArrayList;

final class ExamResult {
    private final String subjectName;
    private final int marks;
    private final List<String> studentRemarks;

    public ExamResult(String subjectName, int marks, List<String> remarks) {
        this.subjectName = subjectName;
        this.marks = marks;
        // Defensive copy in constructor protects internal state from external mutation
        this.studentRemarks = new ArrayList<>(remarks);
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getMarks() {
        return marks;
    }

    public List<String> getStudentRemarks() {
        // Defensive copy in getter prevents callers from modifying internal remarks
        return new ArrayList<>(studentRemarks);
    }
}

public class ImmutableExamResult {
    public static void main(String[] args) {
        List<String> remarks = new ArrayList<>();
        remarks.add("Passed with distinction");

        ExamResult result = new ExamResult("Java Lab", 92, remarks);

        System.out.println(result.getSubjectName() + ": " + result.getMarks());
        System.out.println("Remarks: " + result.getStudentRemarks());

        // Modifying the external list has no effect on the immutable ExamResult object
        remarks.add("Extra credit awarded");
        System.out.println("Safe Remarks: " + result.getStudentRemarks());
    }
}