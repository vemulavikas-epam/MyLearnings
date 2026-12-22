//Exception Propagation
// Propagation means an exception travels back through the methods that called each other.
// Here, readSchedule() fails, publishSchedule() passes the failure on, and main() handles it.

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class ExamScheduleApp {
    static String readSchedule(Path file) throws IOException {
        return Files.readString(file);
    }

    static void publishSchedule(Path file) throws IOException {
        String schedule = readSchedule(file);
        System.out.println("Exam schedule: " + schedule);
    }

    public static void main(String[] args) {
        try {
            publishSchedule(Path.of("exam-schedule.txt"));
        } catch (IOException e) {
            System.out.println("Could not publish the exam schedule: " + e.getMessage());
        }
    }
}