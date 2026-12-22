/*
 * "IS-A" VS "HAS-A" RELATIONSHIPS:
 *
 * 1. "IS-A" (Inheritance):
 * Represents generalization/specialization. Achieved using 'extends'.
 * Example: An EngineeringExam IS-A UniversityExam.
 *
 * 2. "HAS-A" (Composition / Association):
 * Represents ownership or containment. Achieved by holding an object reference inside another class.
 * Example: An ExamRoom HAS-A Proctor (or an EngineeringExam HAS-A QuestionPaper).
 *
 */

// "HAS-A" relationship: QuestionPaper belongs to the Exam
class QuestionPaper {
    private String subject;

    public QuestionPaper(String subject) {
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }
}

// "IS-A" relationship: EngineeringExam is a type of UniversityExam
class UniversityExam {
    protected String examName;

    public UniversityExam(String examName) {
        this.examName = examName;
    }
}

class EngineeringExam extends UniversityExam { // IS-A relationship
    private QuestionPaper questionPaper; // HAS-A relationship

    public EngineeringExam(String examName, QuestionPaper questionPaper) {
        super(examName);
        this.questionPaper = questionPaper;
    }

    public void startExam() {
        System.out.println("Starting " + examName + " with paper: " + questionPaper.getSubject());
    }
}

public class UniversityExamRelationship {
    public static void main(String[] args) {
        QuestionPaper paper = new QuestionPaper("Java Programming");

        // EngineeringExam IS-A UniversityExam AND HAS-A QuestionPaper
        EngineeringExam exam = new EngineeringExam("Midterm", paper);
        exam.startExam();
    }
}