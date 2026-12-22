/*
Hybrid Inheritance is a combination of two or more types of inheritance (such as combining Multilevel and Hierarchical inheritance into a single system).

Real-World Scenario using our Exam System:
Imagine a university where:

Every college takes a University Exam (Hierarchical base).
Engineering colleges branch out into Engineering Exams (Multilevel step 1).
Computer Science colleges branch further into AI & Machine Learning Specialization Exams (Multilevel step 2).
At the same time, specialized exams also need to implement an Interface for online security rules (Multiple inheritance via interfaces).
This combination of Hierarchical + Multilevel + Interfaces creates a Hybrid Inheritance structure.
 */
// 1. Interface for online security (Part of multiple inheritance via interfaces)
interface SecureExam {
    void encryptQuestionPaper();
}

// 2. Parent Class (Base)
class UniversityExam {
    public void verifyHallTicket() {
        System.out.println("Verifying student ID and hall ticket...");
    }
}

// 3. Child Class 1 (Hierarchical branch)
class MedicalExam extends UniversityExam {
    public void conductClinicalTest() {
        System.out.println("Conducting medical clinical test.");
    }
}

// 4. Child Class 2 (Multilevel step 1)
class EngineeringExam extends UniversityExam {
    public void conductLabTest() {
        System.out.println("Conducting engineering lab test.");
    }
}

// 5. Grandchild Class (Multilevel step 2 + implementing an Interface = Hybrid!)
class ArtificialIntelligenceExam extends EngineeringExam implements SecureExam {

    // Implementing interface method
    @Override
    public void encryptQuestionPaper() {
        System.out.println("Encrypting AI exam papers with military-grade security.");
    }

    public void conductPythonCodingTest() {
        System.out.println("Conducting Python & TensorFlow machine learning practical exam.");
    }
}

public class HybridInheritance {
    public static void main(String[] args) {
        ArtificialIntelligenceExam aiExam = new ArtificialIntelligenceExam();

        // 1. Inherited from grandparent (UniversityExam) via Multilevel:
        aiExam.verifyHallTicket();

        // 2. Inherited from parent (EngineeringExam) via Multilevel:
        aiExam.conductLabTest();

        // 3. Implemented from Interface (SecureExam):
        aiExam.encryptQuestionPaper();

        // 4. Its own unique method:
        aiExam.conductPythonCodingTest();
    }
}