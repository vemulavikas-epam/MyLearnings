// A functional interface declares one action. Here, it checks exam eligibility.
// Use a lambda to define the rule and call isEligible() to apply it.

@FunctionalInterface
interface ExamEligibility {
    boolean isEligible(int attendance);
}

public class ExamSystem {
    public static void main(String[] args) {
        ExamEligibility theoryExam = attendance -> attendance >= 75;
        ExamEligibility labExam = attendance -> attendance >= 80;

        System.out.println("Theory exam: " + theoryExam.isEligible(78)); // true
        System.out.println("Lab exam: " + labExam.isEligible(78));       // false
    }
}