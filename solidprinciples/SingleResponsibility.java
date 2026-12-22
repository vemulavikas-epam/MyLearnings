// Single Responsibility Principle: a class should have one reason to change.
// ExamEligibility handles the attendance rule. ResultPublisher handles the result notice.

public class UniversityExamWithSRP {
    static class ExamEligibility {
        boolean isEligible(int attendancePercent) {
            return attendancePercent >= 75;
        }
    }

    static class ResultPublisher {
        void publishResult(String studentName, String examName, int marks) {
            System.out.println(studentName + " scored " + marks + " in " + examName);
        }
    }

    public static void main (String[] args) {
        ExamEligibility eligibility = new ExamEligibility();
        ResultPublisher publisher = new ResultPublisher();

        if (eligibility.isEligible(80)) {
            publisher.publishResult("Akash", "Java Lab", 85);
        }
    }
}