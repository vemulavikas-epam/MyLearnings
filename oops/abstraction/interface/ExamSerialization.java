// Serializable marks an exam result so Java can write it to a byte stream.
// The marker has no methods; ObjectOutputStream does the writing.

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class ExamSerialization {
    static class ExamResult implements Serializable {
        private static final long serialVersionUID = 1L;

        String subject;
        int marks;

        ExamResult(String subject, int marks) {
            this.subject = subject;
            this.marks = marks;
        }
    }

    public static void main(String[] args) throws IOException {
        ExamResult result = new ExamResult("Java Lab", 85);

        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream output = new ObjectOutputStream(bytes)) {
            output.writeObject(result);
        }

        System.out.println("Exam result written: " + bytes.size() + " bytes");
    }
}