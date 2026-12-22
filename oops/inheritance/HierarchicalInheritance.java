Inheritance is an Object-Oriented Programming concept where one class (child/subclass) can inherit properties (variables) and behaviors (methods) from another class (parent/superclass).
It promotes code reusability. Instead of writing the same code over and over again for similar classes, you write it once in a parent class and let child classes inherit it automatically.

// 1. PARENT CLASS: General Exam System
class UniversityExam {
    String examName;
    int totalMarks;

    // Shared behavior for ALL colleges
    public void verifyHallTicket() {
        System.out.println("Verifying student ID and hall ticket...");
    }

    public void publishResults() {
        System.out.println("Uploading results to the central university portal.");
    }
}

// 2. CHILD CLASS 1: Engineering College Exam
class EngineeringExam extends UniversityExam {
    // Inherits verifyHallTicket() and publishResults() automatically!

    // Unique behavior for Engineering
    public void conductCodingTest() {
        System.out.println("Conducting 3-hour practical Java programming lab exam.");
    }
}

// 3. CHILD CLASS 2: Medical College Exam
class MedicalExam extends UniversityExam {
    // Inherits verifyHallTicket() and publishResults() automatically!

    // Unique behavior for Medical
    public void conductVivaAndClinical() {
        System.out.println("Conducting patient diagnosis viva and clinical practical.");
    }
}

public class HierachicalInheritance {
    public static void main(String[] args) {
        // Engineering Exam
        EngineeringExam engExam = new EngineeringExam();
        engExam.examName = "B.Tech Semester 4";

        engExam.verifyHallTicket();   // Inherited from parent!
        engExam.conductCodingTest();  // Engineering specific!
        engExam.publishResults();     // Inherited from parent!

        System.out.println("-------------------------");

        // Medical Exam
        MedicalExam medExam = new MedicalExam();
        medExam.examName = "MBBS Final Year";

        medExam.verifyHallTicket();     // Inherited from parent!
        medExam.conductVivaAndClinical();// Medical specific!
        medExam.publishResults();       // Inherited from parent!
    }
}