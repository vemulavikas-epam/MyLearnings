// Constructor chaining means one constructor calls another to initialize the same object.
// Use this(...) to call another constructor in the same class.
// Use super(...) to call a constructor in the parent class.
// This keeps the exam name and duration setup in one place instead of repeating it.

class UniversityExam {
    String examName;

    UniversityExam(String examName) {
        this.examName = examName;
    }
}

class EngineeringExam extends UniversityExam {
    int durationHours;

    EngineeringExam(String examName) {
        this(examName, 3);
    }

    EngineeringExam(String examName, int durationHours) {
        super(examName);
        this.durationHours = durationHours;
    }

    void showDetails() {
        System.out.println(examName + ": " + durationHours + " hours");
    }
}

public class ConstructorChaining {
    public static void main(String[] args) {
        EngineeringExam javaLab = new EngineeringExam("Java Lab");
        EngineeringExam cadLab = new EngineeringExam("CAD Lab", 2);

        javaLab.showDetails();
        cadLab.showDetails();
    }
}