// Parent Class
//just one class is inherited by one subclass so its single inheritance
class UniversityExam {
    public void verifyHallTicket() {
        System.out.println("Verifying hall ticket...");
    }
}

// Child Class extending the single parent
class EngineeringExam extends UniversityExam {
    public void conductCodingTest() {
        System.out.println("Conducting coding test.");
    }
}