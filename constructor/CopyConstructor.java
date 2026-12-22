// A copy constructor takes an existing object of the same class and copies its field values.
// Use new Student(student1) to create a separate student with the same name and age.

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    Student(Student otherStudent) {
        this.name = otherStudent.name;
        this.age = otherStudent.age;
    }
}

public class CopyConstructor {
    public static void main(String[] args) {
        Student student1 = new Student("Alice", 20);
        Student student2 = new Student(student1);

        student2.age = 21;

        System.out.println(student1.name + ": " + student1.age); // Alice: 20
        System.out.println(student2.name + ": " + student2.age); // Alice: 21
    }
}