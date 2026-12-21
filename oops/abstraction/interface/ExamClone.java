// Cloneable lets Object.clone() make a shallow copy of the schedule.
// Our copy() method calls super.clone(); the marker itself does not provide a method.

public class ExamClone {
    static class ExamSchedule implements Cloneable {
        String room;

        ExamSchedule(String room) {
            this.room = room;
        }

        ExamSchedule copy() throws CloneNotSupportedException {
            return (ExamSchedule) super.clone();
        }
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        ExamSchedule original = new ExamSchedule("Lab A");
        ExamSchedule copy = original.copy();

        copy.room = "Lab B";

        System.out.println("Original: " + original.room); // Lab A
        System.out.println("Copy: " + copy.room);         // Lab B
    }
}