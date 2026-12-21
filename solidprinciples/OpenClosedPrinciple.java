// The university checks the college type to decide which exam to conduct.
// Adding an Arts exam means adding another condition to runExam().

public class UniversityExamWithoutOCP {
    static void runExam(String collegeType) {
        if ("Engineering".equals(collegeType)) {
            System.out.println("Conducting a coding lab exam.");
        } else if ("Medical".equals(collegeType)) {
            System.out.println("Conducting a clinical practical.");
        } else {
            throw new IllegalArgumentException("Unknown college type: " + collegeType);
        }
    }

    public static void main(String[] args) {
        runExam("Engineering");
        runExam("Medical");
    }
}

