// UniversityExam promises that every exam can conduct a coding test.
// MedicalExam breaks that promise when the university tries to run it.

 class UniversityExamWithoutLSP {
    static class UniversityExam {
        void conductCodingTest() {
            System.out.println("Conducting a coding lab exam.");
        }
    }

    static class EngineeringExam extends UniversityExam {
        // Uses the inherited coding test.
    }

    static class MedicalExam extends UniversityExam {
        @Override
        void conductCodingTest() {
            throw new UnsupportedOperationException("This medical exam is a clinical practical.");
        }
    }

    static void runExam(UniversityExam exam) {
        exam.conductCodingTest();
    }

    public static void main(String[] args) {
        runExam(new EngineeringExam()); // Works
        runExam(new MedicalExam());     // Compiles, but throws an exception
    }
}

// Liskov Substitution Principle: every child class must keep its parent's promise.
// The university asks each college to conduct an exam, not necessarily a coding test.

public class LiskovSubstitution {
    static abstract class UniversityExam {
        abstract void conductExam();
    }

    static class EngineeringExam extends UniversityExam {
        @Override
        void conductExam() {
            System.out.println("Conducting a coding lab exam.");
        }
    }

    static class MedicalExam extends UniversityExam {
        @Override
        void conductExam() {
            System.out.println("Conducting a clinical practical.");
        }
    }

    static void runExam(UniversityExam exam) {
        exam.conductExam();
    }

    public static void main(String[] args) {
        runExam(new EngineeringExam());
        runExam(new MedicalExam());
    }
}