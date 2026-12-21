/*
 Multilevel Inheritance
Definition: A class inherits from a parent, and then another class inherits from that child (a chain: A -> B -> C).
Scenario: The University has a standard exam (UniversityExam), which branches into an Engineering Exam (EngineeringExam), which further branches into a specialized Computer Science Exam (ComputerScienceExam).
 */
// Grandparent Class
class UniversityExam {
    public void verifyHallTicket() {
        System.out.println("Verifying hall ticket...");
    }
}

// Parent Class (Inherits from UniversityExam)
class EngineeringExam extends UniversityExam {
    public void conductLabTest() {
        System.out.println("Conducting engineering lab test.");
    }
}

// Child Class (Inherits from EngineeringExam - Multilevel!)
class ComputerScienceExam extends EngineeringExam {
    public void conductCompilerTest() {
        System.out.println("Conducting advanced compiler design exam.");
    }
}

// Usage: ComputerScienceExam gets methods from BOTH EngineeringExam and UniversityExam!