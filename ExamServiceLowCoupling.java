// Low coupling means classes are independent and communicate through interfaces.
// ExamEvaluationService doesn't care which database is used, as long as it implements ExamRepository.

interface ExamRepository {
    void saveResult(String studentName, String grade);
}

class SqlExamRepository implements ExamRepository {
    public void saveResult(String studentName, String grade) {
        System.out.println("Saving " + studentName + "'s " + grade + " to SQL Database.");
    }
}

class ExamEvaluationService {
    private ExamRepository repository; // Loosely coupled via interface

    public ExamEvaluationService(ExamRepository repository) {
        this.repository = repository;
    }

    public void processResult(String studentName, String grade) {
        repository.saveResult(studentName, grade);
    }
}

public class ExamServiceLowCoupling {
    public static void main(String[] args) {
        ExamRepository repo = new SqlExamRepository();
        ExamEvaluationService service = new ExamEvaluationService(repo);

        service.processResult("Akash", "Grade A");
    }
}