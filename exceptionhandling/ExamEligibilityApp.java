/*Create a custom exception when a university rule needs a meaningful failure name.
 Use throw to raise it and super(message) to make the reason available to the caller.
 
 */
public class ExamEligibilityApp {
    static class LowAttendanceException extends Exception {
        LowAttendanceException(String message) {
            super(message);
        }
    }

    static void checkEligibility(int attendance) throws LowAttendanceException {
        if (attendance < 75) {
            throw new LowAttendanceException(
                    "Attendance is " + attendance + "%. At least 75% is required."
            );
        }
    }

    public static void main(String[] args) {
        try {
            checkEligibility(68);
            System.out.println("Hall ticket approved.");
        } catch (LowAttendanceException e) {
            System.out.println(e.getMessage());
        }
    }
}