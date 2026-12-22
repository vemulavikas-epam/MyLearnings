/*
Checked Exception
A custom exception that directly extends Exception is checked.
The caller must catch it or declare it with throws.
 */
public class ExamRoomBooking {
    static class RoomUnavailableException extends Exception {
        RoomUnavailableException(String message) {
            super(message);
        }
    }

    static void bookRoom(int students, int seats) throws RoomUnavailableException {
        if (students > seats) {
            throw new RoomUnavailableException("Not enough seats. Choose a larger room.");
        }
        System.out.println("Exam room booked.");
    }

    public static void main(String[] args) {
        try {
            bookRoom(60, 40);
        } catch (RoomUnavailableException e) {
            System.out.println(e.getMessage());
        }
    }
}