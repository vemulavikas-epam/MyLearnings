//A class should have only one job.
//BAD: User handles data, database saving, and email notifications all at once!
class User {
    String name;
    public void saveToDatabase() { /* Database SQL code */ }
    public void sendWelcomeEmail() { /* SMTP Email code */ }
}

//  GOOD: Responsibilities are separated into distinct classes
class User {
    String name;
    public User(String name) { this.name = name; }
}

class UserRepository {
    public void saveToDatabase(User user) {
        System.out.println("Saving " + user.name + " to database.");
    }
}

class EmailService {
    public void sendWelcomeEmail(User user) {
        System.out.println("Sending welcome email to " + user.name);
    }
}