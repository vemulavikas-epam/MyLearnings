// The university checks the college type to decide which exam to conduct.
// Adding an Arts exam means adding another condition to runExam().

 class UniversityExamWithoutOCP {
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



// Open/Closed Principle: add new exam types without changing runExam().
// Each exam implements UniversityExam and provides its own conductExam() method.

interface UniversityExam {
    void conductExam();
}

class EngineeringExam implements UniversityExam {
    @Override
    public void conductExam() {
        System.out.println("Conducting a coding lab exam.");
    }
}

class MedicalExam implements UniversityExam {
    @Override
    public void conductExam() {
        System.out.println("Conducting a clinical practical.");
    }
}

// A new exam type fits the same interface.
class ArtsExam implements UniversityExam {
    @Override
    public void conductExam() {
        System.out.println("Conducting an essay exam.");
    }
}

public class OpenClosedPrinciple {
    static void runExam(UniversityExam exam) {
        exam.conductExam();
    }

    public static void main(String[] args) {
        runExam(new EngineeringExam());
        runExam(new MedicalExam());
        runExam(new ArtsExam());
    }
}