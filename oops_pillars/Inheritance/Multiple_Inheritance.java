/*
Multiple Inheritance (Achieved via Interfaces in Java)
Definition: A class implements multiple interfaces (since Java doesn't allow a class to extend multiple parent classes directly).
Scenario: A special final-year exam needs rules from both an OnlineExam system and a PracticalExam system.
 */

// Interface 1
interface OnlineExam {
    void setupProctoringSoftware();
}

// Interface 2
interface PracticalExam {
    void setupLabEquipment();
}

// Implementing MULTIPLE interfaces in a single class
class FinalYearProjectExam implements OnlineExam, PracticalExam {
    @Override
    public void setupProctoringSoftware() {
        System.out.println("Setting up AI webcams for online proctoring.");
    }

    @Override
    public void setupLabEquipment() {
        System.out.println("Setting up hardware and lab benches.");
    }
}