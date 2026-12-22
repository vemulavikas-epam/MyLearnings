// Synchronized locks a method so only one thread can access it at a time.
// This prevents data corruption (race conditions) when multiple threads modify shared data.


class SharedExamDatabase {
    private int totalEvaluatedExams = 0;

    // Only one teacher thread can enter this method at a time.
    public synchronized void incrementEvaluations() {
        totalEvaluatedExams++;
    }

    public synchronized int getTotalEvaluations() {
        return totalEvaluatedExams;
    }
}

public class ExamResultSynchronizer {
    public static void main(String[] args) throws InterruptedException {
        SharedExamDatabase db = new SharedExamDatabase();

        // Two threads trying to update the counter simultaneously
        Thread teacher1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) { db.incrementEvaluations(); }
        });

        Thread teacher2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) { db.incrementEvaluations(); }
        });

        teacher1.start();
        teacher2.start();

        teacher1.join();
        teacher2.join();

        System.out.println("Total evaluated exams: " + db.getTotalEvaluations()); // Always 2000
    }
}