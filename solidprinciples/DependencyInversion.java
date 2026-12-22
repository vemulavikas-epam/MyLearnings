// The exam registration service creates its own MySQL store.
// Switching databases means changing the registration service itself.

class UniversityExamWithoutDIP {
    static class MySQLRegistrationStore {
        public void save(String student, String exam) {
            System.out.println("MySQL: " + student + " registered for " + exam);
        }
    }

    static class ExamRegistrationService {
        private final MySQLRegistrationStore store = new MySQLRegistrationStore();

        public void register(String student, String exam) {
            store.save(student, exam);
        }
    }

    public static void main(String[] args) {
        ExamRegistrationService service = new ExamRegistrationService();
        service.register("Akash", "Java Lab");
    }
}