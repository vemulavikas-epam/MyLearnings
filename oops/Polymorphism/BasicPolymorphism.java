/*The IT Company Scenario: Employee Performance Reviews
Imagine you are building an HR Management Software for an IT company (like TCS, Infosys, or Google). Every year, the HR system needs to conduct annual reviews and calculate bonuses for different types of employees.
 */
/*un-Time Polymorphism (Method Overriding)
The Scenario: Every employee in the company undergoes a performance review, but how they are evaluated depends entirely on their role.

The HR system sends out a single universal command: employee.conductReview();
Software Design:
Base class Employee has a generic conductReview() method.
Developer overrides it to check coding output and GitHub pull requests.
Tester overrides it to check bug-finding metrics and automation test coverage.
Manager overrides it to check team delivery milestones and client feedback.
 */
class Employee {
    public void conductReview() {
        System.out.println("Conducting general employee review.");
    }
}

class Developer extends Employee {
    @Override
    public void conductReview() {
        System.out.println("Reviewing GitHub commits, code quality, and pull requests.");
    }
}

class Tester extends Employee {
    @Override
    public void conductReview() {
        System.out.println("Reviewing bug logs, test case coverage, and automation reports.");
    }
}

class Manager extends Employee {
    @Override
    public void conductReview() {
        System.out.println("Reviewing team sprint velocity, project delivery, and client satisfaction.");
    }
}

public class HRSystem {
    public static void main(String[] args) {
        // Polymorphic Array: An array of 'Employee' holding different specialized roles
        Employee[] team = { new Developer(), new Tester(), new Manager() };

        // Running reviews for everyone with a single loop!
        for (Employee emp : team) {
            emp.conductReview(); // Java automatically picks the correct method at runtime!
        }
    }
}