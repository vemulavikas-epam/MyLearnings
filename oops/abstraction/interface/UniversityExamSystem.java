
//Marker Interface(Custom)
// A marker interface has no methods. Here, it marks exams that need a lab.
// Use implements to add the marker and instanceof to check for it.
// A marker interface in Java is an empty interface that labels a class. It tells the program something about an object without requiring the class to implement any methods.
interface RequiresLab {
}

class UniversityExam {
}

class CodingExam extends UniversityExam implements RequiresLab {
}

class WrittenExam extends UniversityExam {
}

public class UniversityExamSystem {
    static void assignRoom(UniversityExam exam) {
        if (exam instanceof RequiresLab) {
            System.out.println("Assign a computer lab.");
        } else {
            System.out.println("Assign a regular exam hall.");
        }
    }

    public static void main(String[] args) {
        assignRoom(new CodingExam());  // Assign a computer lab.
        assignRoom(new WrittenExam()); // Assign a regular exam hall.
    }
}