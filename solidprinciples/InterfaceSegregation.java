// One interface groups written exams and coding labs together.
// An arts exam must implement conductCodingLab() even though it only has a written paper.

class UniversityExamWithoutISP {
    interface UniversityExam {
        void conductWrittenExam();
        void conductCodingLab();
    }

    static class ArtsExam implements UniversityExam {
        @Override
        public void conductWrittenExam() {
            System.out.println("Conducting an arts essay exam.");
        }

        @Override
        public void conductCodingLab() {
            throw new UnsupportedOperationException("No coding lab for this exam.");
        }
    }

    static void scheduleWrittenExam(UniversityExam exam) {
        exam.conductWrittenExam();
    }

    public static void main(String[] args) {
        scheduleWrittenExam(new ArtsExam());
    }
}

// Interface Segregation Principle: use separate interfaces for separate exam activities.
// The written exam scheduler needs only WrittenExam, not the coding lab method.

public class UniversityExamWithISP {
    interface WrittenExam {
        void conductWrittenExam();
    }

    interface CodingLab {
        void conductCodingLab();
    }

    static class ArtsExam implements WrittenExam {
        @Override
        public void conductWrittenExam() {
            System.out.println("Conducting an arts essay exam.");
        }
    }

    static class EngineeringExam implements WrittenExam, CodingLab {
        @Override
        public void conductWrittenExam() {
            System.out.println("Conducting an engineering theory exam.");
        }

        @Override
        public void conductCodingLab() {
            System.out.println("Conducting a Java coding lab.");
        }
    }

    static void scheduleWrittenExam(WrittenExam exam) {
        exam.conductWrittenExam();
    }

    static void scheduleCodingLab(CodingLab exam) {
        exam.conductCodingLab();
    }

    public static void main(String[] args) {
        ArtsExam arts = new ArtsExam();
        EngineeringExam engineering = new EngineeringExam();

        scheduleWrittenExam(arts);
        scheduleWrittenExam(engineering);
        scheduleCodingLab(engineering);
    }
}