// User stores profile data, saves it, and sends email.
// A change to the database or the welcome email means editing the same class.

public class RegistrationWithoutSRP {
    static class User {
        private final String name;

        User(String name) {
            this.name = name;
        }

        void saveToDatabase() {
            System.out.println("Saving " + name + " to the database.");
        }

        void sendWelcomeEmail() {
            System.out.println("Sending a welcome email to " + name + ".");
        }
    }

    public static void main(String[] args) {
        User user = new User("Alice");
        user.saveToDatabase();
        user.sendWelcomeEmail();
    }
}

