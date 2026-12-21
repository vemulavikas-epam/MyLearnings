class copyConstructor{
    String name;
    int age;

    // 1. Normal Parameterized Constructor
    public copyConstructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 2. COPY CONSTRUCTOR: Takes another 'Student' object as an argument
    public copyConstructor(copyConstructor otherStudent) {
        this.name = otherStudent.name; // Copying the name
        this.age = otherStudent.age;   // Copying the age
    }
}

public class Main {
    public static void main(String[] args) {
        // Create the original student
        copyConstructor student1 = new copyConstructor("Alice", 20);

        // Use the Copy Constructor to create an exact duplicate
        copyConstructor student2 = new copyConstructor(student1);

        System.out.println(student2.name); // Prints: Alice
        System.out.println(student2.age);  // Prints: 20
    }
}