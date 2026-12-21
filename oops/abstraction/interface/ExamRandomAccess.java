// RandomAccess marks a list that supports fast access by index.
// Use instanceof to check whether a list has this marker.


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.RandomAccess;

public class ExamRandomAccess {
    public static void main(String[] args) {
        List<String> exams = List.of("Java Lab", "Medical Viva", "Arts Theory");

        List<String> arrayList = new ArrayList<>(exams);
        List<String> linkedList = new LinkedList<>(exams);

        System.out.println(arrayList.get(1));                 // Medical Viva
        System.out.println(linkedList.get(1));                // Medical Viva

        System.out.println(arrayList instanceof RandomAccess);  // true
        System.out.println(linkedList instanceof RandomAccess); // false
    }
}