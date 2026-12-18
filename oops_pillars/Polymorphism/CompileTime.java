/*The Scenario: In the same IT company, developers use a Logger tool to log system messages or errors into the company's database. Depending on what information they want to record, they call the logMessage() method with different inputs.

Software Design: A single class Logger has multiple methods named logMessage() with different parameter signatures.
        💻 Code Implementation:*/
class Logger {
    // 1. Log a simple string message
    public void logMessage(String message) {
        System.out.println("LOG: " + message);
    }

    // 2. Log an error with a specific error code
    public void logMessage(String message, int errorCode) {
        System.out.println("ERROR [" + errorCode + "]: " + message);
    }

    // 3. Log an error along with the user ID who caused it
    public void logMessage(String message, int errorCode, String userId) {
        System.out.println("USER ERROR [" + errorCode + "] for User " + userId + ": " + message);
    }
}

public class Main {
    public static void main(String[] args) {
        Logger logger = new Logger();

        // The compiler decides which method to run based on the arguments passed:
        logger.logMessage("Server started successfully.");
        // Calls the 1-arg method

        logger.logMessage("Database connection failed.", 500);
        // Calls the 2-arg method

        logger.logMessage("Unauthorized file access.", 403, "User_9921");
        // Calls the 3-arg method
    }
}