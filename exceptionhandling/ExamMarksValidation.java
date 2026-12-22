//Unchecked example
// Use IllegalArgumentException when a caller passes marks outside the allowed range.
// It is unchecked, so Java does not require a catch block or a throws declaration.

public class ExamMarksValidation {
    static void recordMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        System.out.println("Recorded marks: " + marks);
    }

    public static void main(String[] args) {
        try {
            recordMarks(120);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}