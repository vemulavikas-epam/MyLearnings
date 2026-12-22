// String is immutable (any modification creates a new object in memory).
// StringBuilder is mutable and fast, but not thread-safe (ideal for single-threaded loops).
// StringBuffer is mutable and thread-safe (synchronized methods, slower due to locking overhead).

public class ExamTranscriptBuilder {
    public static void main(String[] args) {
        // 1. String (Immutable): Every concatenation creates a brand-new object in memory
        String studentName = "Akash";
        studentName = studentName + " Kumar"; // Creates a new String object!
        System.out.println("String Result: " + studentName);

        // 2. StringBuilder (Mutable, Fast, Not Thread-Safe): Modifies the same buffer
        StringBuilder transcript = new StringBuilder("Student: Akash");
        transcript.append(" | Exam: Java Lab");
        transcript.append(" | Grade: A");
        System.out.println("StringBuilder Result: " + transcript.toString());

        // 3. StringBuffer (Mutable, Thread-Safe): Safe for multiple threads running concurrently
        StringBuffer secureLog = new StringBuffer("System Log: ");
        secureLog.append("Exam paper uploaded successfully.");
        System.out.println("StringBuffer Result: " + secureLog.toString());
    }
}