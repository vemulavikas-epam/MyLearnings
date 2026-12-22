/*Generic Exception
Use try for code that might fail and catch to handle the failure.
catch (Exception e) is a general handler. Prefer a specific catch when you know the cause.
Here, Integer.parseInt("absent") throws NumberFormatException. The general handler catches it because NumberFormatException is a type of Exception. For this particular operation, catch (NumberFormatException e) would be more precise.
*/
public class ExamMarksApp {
    public static void main(String[] args) {
        String enteredMarks = "absent";

        try {
            int marks = Integer.parseInt(enteredMarks);
            System.out.println("Exam marks: " + marks);
        } catch (Exception e) {
            System.out.println("Could not read marks from: " + enteredMarks);
        }
    }
}